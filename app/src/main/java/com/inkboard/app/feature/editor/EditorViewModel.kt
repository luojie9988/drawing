package com.inkboard.app.feature.editor

import android.app.Application
import android.graphics.Bitmap
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.inkboard.app.domain.brush.BrushSettings
import com.inkboard.app.domain.brush.BrushTool
import com.inkboard.app.domain.brush.StrokePoint
import com.inkboard.app.domain.canvas.DrawingDocument
import com.inkboard.app.domain.canvas.Layer
import com.inkboard.app.domain.lesson.Lesson
import com.inkboard.app.domain.lesson.LessonType
import com.inkboard.app.inkBoard
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

data class LayerUi(
    val id: String,
    val name: String,
    val isVisible: Boolean,
    val isLocked: Boolean,
    val opacity: Float,
    val isBackground: Boolean,
    val isActive: Boolean
)

class EditorViewModel(
    application: Application,
    private val projectId: String,
    private val lessonId: String?
) : AndroidViewModel(application) {

    private val projects = application.inkBoard.projectRepository
    private val lessons = application.inkBoard.lessonRepository
    private val settings = application.inkBoard.settingsRepository

    var document by mutableStateOf<DrawingDocument?>(null)
        private set
    var projectName by mutableStateOf("未命名画板")
        private set
    var isLoading by mutableStateOf(true)
        private set
    var brush by mutableStateOf(
        BrushSettings(
            size = settings.defaultBrushSize,
            pressureEnabled = settings.pressureEnabled
        )
    )
        private set
    var recentColors = mutableStateListOf(
        Color(0xFF2A2622),
        Color(0xFFC45C26),
        Color(0xFFE8A54B),
        Color(0xFFE8364F),
        Color(0xFF3D7EA6),
        Color(0xFFE8E8E8)
    )
        private set

    var customColors = mutableStateListOf<Color>()
        private set

    var layerUi = mutableStateListOf<LayerUi>()
        private set
    var canUndo by mutableStateOf(false)
        private set
    var canRedo by mutableStateOf(false)
        private set
    var revision by mutableIntStateOf(0)
        private set
    var message by mutableStateOf<String?>(null)
        private set

    var lesson by mutableStateOf<Lesson?>(null)
        private set
    var lessonStep by mutableIntStateOf(0)
        private set
    var showReference by mutableStateOf(true)
        private set
    var referenceBitmap by mutableStateOf<Bitmap?>(null)
        private set

    private var autoSaveJob: Job? = null
    private var dirty = false

    init {
        customColors.addAll(settings.loadCustomColors().map { Color(it) })
        viewModelScope.launch {
            load()
            startAutoSave()
        }
    }

    private suspend fun load() {
        isLoading = true
        val loaded = projects.loadDocument(projectId)
        if (loaded != null) {
            val (meta, doc) = loaded
            projectName = meta.name
            document = doc
            lessonStep = meta.lessonStep
            showReference = meta.showReference
            val lid = lessonId ?: meta.lessonId
            if (lid != null) {
                lesson = lessons.get(lid)
                refreshReference()
            }
            // Coloring lessons often restore onto a locked line-art layer; switch to paint layer.
            if (doc.ensureDrawableActiveLayer()) {
                refreshLayers()
            }
            // Existing projects may still have opaque white line-art; rebuild coloring line layer.
            repairColoringLineArtIfNeeded(doc, lid ?: meta.lessonId)
        }
        refreshLayers()
        syncUndoFlags()
        isLoading = false
    }

    private fun startAutoSave() {
        autoSaveJob?.cancel()
        autoSaveJob = viewModelScope.launch {
            val interval = settings.autoSaveSeconds.coerceAtLeast(10) * 1000L
            while (isActive) {
                delay(interval)
                if (dirty) save(silent = true)
            }
        }
    }

    fun onToolSelected(tool: BrushTool) {
        brush = brush.copy(tool = tool)
    }

    fun onColorSelected(color: Color) {
        brush = brush.copy(color = color, tool = if (brush.tool.isEyedropper) BrushTool.PENCIL else brush.tool)
        val existing = recentColors.indexOfFirst { it.toArgbCompat() == color.toArgbCompat() }
        if (existing >= 0) recentColors.removeAt(existing)
        recentColors.add(0, color)
        while (recentColors.size > 10) recentColors.removeAt(recentColors.lastIndex)
    }

    fun addCustomColor(color: Color) {
        val argb = color.toArgbCompat()
        val existing = customColors.indexOfFirst { it.toArgbCompat() == argb }
        if (existing >= 0) customColors.removeAt(existing)
        customColors.add(0, color)
        while (customColors.size > 16) customColors.removeAt(customColors.lastIndex)
        settings.saveCustomColors(customColors.map { it.toArgbCompat() })
    }

    fun onSizeChanged(size: Float) {
        brush = brush.copy(size = size.coerceIn(2f, 80f))
    }

    fun onOpacityChanged(opacity: Float) {
        brush = brush.copy(opacity = opacity.coerceIn(0.05f, 1f))
    }

    fun beginStroke(x: Float, y: Float, pressure: Float) {
        val doc = document ?: return
        if (brush.tool.isEyedropper) {
            val sampled = doc.eyedrop(x, y) ?: return
            onColorSelected(Color(sampled))
            bump()
            return
        }
        doc.ensureDrawableActiveLayer()
        refreshLayers()
        val active = doc.activeLayer()
        if (active == null || active.isLocked || !active.isVisible) {
            message = "当前图层已锁定，请选择「涂色」或「练习」图层再画"
            return
        }
        val p = StrokePoint(x, y, pressure)
        if (doc.beginStroke(p, brush)) {
            dirty = true
            syncUndoFlags()
            bump()
        }
    }

    fun continueStroke(x: Float, y: Float, pressure: Float) {
        val doc = document ?: return
        if (brush.tool.isEyedropper || brush.tool.isFill) return
        doc.continueStroke(StrokePoint(x, y, pressure), brush)
        dirty = true
        // Live ink is refreshed via View.invalidate(); skip bump to avoid Compose thrashing
    }

    fun endStroke() {
        document?.endStroke()
        syncUndoFlags()
        bump()
    }

    fun undo() {
        document?.undo()
        dirty = true
        syncUndoFlags()
        bump()
    }

    fun redo() {
        document?.redo()
        dirty = true
        syncUndoFlags()
        bump()
    }

    fun clearCanvas() {
        val doc = document ?: return
        if (doc.clearDrawableContent()) {
            dirty = true
            syncUndoFlags()
            bump()
            message = "已清除画板内容，可用撤销恢复"
        } else {
            message = "没有可清除的图层"
        }
    }

    fun setBackgroundFromUri(uri: android.net.Uri) {
        val doc = document ?: return
        viewModelScope.launch {
            val bmp = withContext(Dispatchers.IO) {
                com.inkboard.app.util.ImageLoader.decodeUri(
                    getApplication(),
                    uri,
                    doc.width,
                    doc.height
                )
            }
            if (bmp == null) {
                message = "无法读取这张图片"
                return@launch
            }
            doc.setBackgroundImage(bmp, android.graphics.Color.WHITE)
            bmp.recycle()
            dirty = true
            syncUndoFlags()
            bump()
            message = "已设置背景图片"
        }
    }

    fun clearBackgroundImage() {
        val doc = document ?: return
        if (doc.clearBackground(android.graphics.Color.WHITE)) {
            dirty = true
            syncUndoFlags()
            bump()
            message = "已清除背景图片"
        }
    }

    fun selectLayer(id: String) {
        document?.setActiveLayer(id)
        refreshLayers()
    }

    fun addLayer() {
        val layer = document?.addLayer()
        if (layer == null) {
            message = "最多 ${Layer.MAX_LAYERS} 个图层"
        } else {
            dirty = true
            refreshLayers()
            bump()
        }
    }

    fun removeLayer(id: String) {
        if (document?.removeLayer(id) == true) {
            dirty = true
            refreshLayers()
            bump()
        } else {
            message = "背景层或最后一层不能删除"
        }
    }

    fun toggleVisibility(id: String) {
        val layer = document?.layers?.find { it.id == id } ?: return
        document?.setLayerVisibility(id, !layer.isVisible)
        dirty = true
        refreshLayers()
        bump()
    }

    fun toggleLock(id: String) {
        val layer = document?.layers?.find { it.id == id } ?: return
        document?.setLayerLocked(id, !layer.isLocked)
        dirty = true
        refreshLayers()
    }

    fun moveLayer(id: String, up: Boolean) {
        if (document?.moveLayer(id, up) == true) {
            dirty = true
            refreshLayers()
            bump()
        }
    }

    fun updateShowReference(show: Boolean) {
        showReference = show
        dirty = true
    }

    fun nextLessonStep() {
        val l = lesson ?: return
        if (l.type != LessonType.STEP_BY_STEP) return
        if (lessonStep < l.steps.lastIndex) {
            lessonStep++
            refreshReference()
            dirty = true
            message = "步骤 ${lessonStep + 1}/${l.steps.size}：${l.steps[lessonStep].title}"
        } else {
            message = "太棒了，本课步骤已完成！"
        }
    }

    fun prevLessonStep() {
        val l = lesson ?: return
        if (l.type != LessonType.STEP_BY_STEP) return
        if (lessonStep > 0) {
            lessonStep--
            refreshReference()
            dirty = true
        }
    }

    fun rename(name: String) {
        projectName = name.ifBlank { projectName }
        dirty = true
    }

    fun save(silent: Boolean = false) {
        val doc = document ?: return
        viewModelScope.launch {
            projects.saveDocument(
                id = projectId,
                name = projectName,
                document = doc,
                lessonId = lesson?.id ?: lessonId,
                lessonStep = lessonStep,
                showReference = showReference
            )
            dirty = false
            if (!silent) message = "已保存到本地"
        }
    }

    fun export() {
        val doc = document ?: return
        viewModelScope.launch {
            val ok = projects.exportToGallery(doc, projectName)
            message = if (ok) "已导出到相册 /Pictures/花生画板" else "导出失败"
        }
    }

    fun consumeMessage() {
        message = null
    }

    private fun refreshReference() {
        val l = lesson ?: return
        referenceBitmap?.recycle()
        referenceBitmap = when (l.type) {
            LessonType.COLORING -> null
            LessonType.TRACING -> lessons.referenceForStep(l, 0)
            LessonType.STEP_BY_STEP -> lessons.referenceForStep(l, lessonStep)
        }
    }

    /**
     * Old coloring projects baked opaque white into the line-art layer, hiding paint underneath.
     * Rebuild that layer with transparent background when detected.
     */
    private fun repairColoringLineArtIfNeeded(doc: DrawingDocument, lessonId: String?) {
        val id = lessonId ?: return
        val lessonInfo = lessons.get(id) ?: return
        if (lessonInfo.type != LessonType.COLORING) return
        val lineLayer = doc.layers.find { it.name == "线稿" }
            ?: doc.layers.find { it.isLocked && !it.isBackground }
            ?: return
        if (!looksLikeOpaqueWhiteSheet(lineLayer.bitmap)) return
        val fixed = com.inkboard.app.data.lesson.LineArtGenerator.create(
            lessonInfo.lineArtAsset ?: lessonInfo.coverAsset,
            doc.width,
            doc.height,
            asReference = false
        )
        doc.replaceLayerImage(lineLayer.id, fixed)
        fixed.recycle()
        dirty = true
        bump()
    }

    private fun looksLikeOpaqueWhiteSheet(bitmap: Bitmap): Boolean {
        val points = listOf(
            0 to 0,
            bitmap.width - 1 to 0,
            0 to bitmap.height - 1,
            bitmap.width - 1 to bitmap.height - 1,
            bitmap.width / 2 to bitmap.height / 2
        )
        var whiteOpaque = 0
        points.forEach { (x, y) ->
            val c = bitmap.getPixel(x, y)
            val a = android.graphics.Color.alpha(c)
            val r = android.graphics.Color.red(c)
            val g = android.graphics.Color.green(c)
            val b = android.graphics.Color.blue(c)
            if (a > 200 && r > 240 && g > 240 && b > 240) whiteOpaque++
        }
        return whiteOpaque >= 3
    }

    private fun refreshLayers() {
        val doc = document ?: return
        layerUi.clear()
        doc.layers.asReversed().forEach { layer ->
            layerUi.add(
                LayerUi(
                    id = layer.id,
                    name = layer.name,
                    isVisible = layer.isVisible,
                    isLocked = layer.isLocked,
                    opacity = layer.opacity,
                    isBackground = layer.isBackground,
                    isActive = layer.id == doc.activeLayerId
                )
            )
        }
    }

    private fun syncUndoFlags() {
        canUndo = document?.canUndo == true
        canRedo = document?.canRedo == true
    }

    private fun bump() {
        revision++
    }

    private fun Color.toArgbCompat(): Int {
        return android.graphics.Color.argb(
            (alpha * 255).toInt().coerceIn(0, 255),
            (red * 255).toInt().coerceIn(0, 255),
            (green * 255).toInt().coerceIn(0, 255),
            (blue * 255).toInt().coerceIn(0, 255)
        )
    }

    override fun onCleared() {
        autoSaveJob?.cancel()
        if (dirty) {
            // best-effort blocking save is avoided; UI should call save on exit
        }
        referenceBitmap?.recycle()
        document?.clearUndo()
        super.onCleared()
    }

    companion object {
        fun factory(
            application: Application,
            projectId: String,
            lessonId: String?
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return EditorViewModel(application, projectId, lessonId) as T
            }
        }
    }
}
