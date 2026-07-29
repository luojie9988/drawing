package com.inkboard.app.domain.canvas

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import com.inkboard.app.domain.brush.BrushSettings
import com.inkboard.app.domain.brush.BrushTool
import com.inkboard.app.domain.brush.StrokePoint
import com.inkboard.app.engine.StrokeRenderer
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

class DrawingDocument(
    val width: Int,
    val height: Int,
    backgroundColor: Int = Color.WHITE,
    initialLayers: List<Layer>? = null
) {
    private val _layers = mutableListOf<Layer>()
    val layers: List<Layer> get() = _layers

    var activeLayerId: String
        private set

    private val undoStack = UndoStack()
    private var pendingUndo: UndoSnapshot? = null
    private val activeStroke = mutableListOf<StrokePoint>()

    val canUndo: Boolean get() = undoStack.canUndo
    val canRedo: Boolean get() = undoStack.canRedo

    init {
        if (initialLayers.isNullOrEmpty()) {
            val bg = Layer.createEmpty("背景", width, height, backgroundColor, isBackground = true)
            val draw = Layer.createEmpty("图层 1", width, height)
            _layers.add(bg)
            _layers.add(draw)
            activeLayerId = draw.id
        } else {
            _layers.addAll(initialLayers)
            activeLayerId = _layers.lastOrNull { !it.isBackground }?.id ?: _layers.last().id
        }
    }

    fun activeLayer(): Layer? = _layers.find { it.id == activeLayerId }

    fun setActiveLayer(id: String) {
        if (_layers.any { it.id == id }) activeLayerId = id
    }

    /** Prefer an unlocked, visible, non-background layer for drawing (e.g. lesson color layer). */
    fun ensureDrawableActiveLayer(): Boolean {
        val current = activeLayer()
        if (current != null && !current.isBackground && !current.isLocked && current.isVisible) {
            return true
        }
        val drawable = _layers.lastOrNull { !it.isBackground && !it.isLocked && it.isVisible }
            ?: return false
        activeLayerId = drawable.id
        return true
    }

    fun replaceLayerImage(layerId: String, source: Bitmap) {
        val layer = _layers.find { it.id == layerId } ?: return
        val canvas = Canvas(layer.bitmap)
        canvas.drawColor(Color.TRANSPARENT, android.graphics.PorterDuff.Mode.CLEAR)
        val paint = Paint(Paint.FILTER_BITMAP_FLAG)
        canvas.drawBitmap(source, 0f, 0f, paint)
    }

    private fun compositeLayersAbove(layerId: String): Bitmap? {
        val index = _layers.indexOfFirst { it.id == layerId }
        if (index < 0 || index >= _layers.lastIndex) return null
        val above = _layers.subList(index + 1, _layers.size).filter { it.isVisible }
        if (above.isEmpty()) return null
        val result = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(result)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        above.forEach { layer ->
            paint.alpha = (layer.opacity * 255).toInt().coerceIn(0, 255)
            canvas.drawBitmap(layer.bitmap, 0f, 0f, paint)
        }
        return result
    }

    fun beginStroke(point: StrokePoint, settings: BrushSettings): Boolean {
        ensureDrawableActiveLayer()
        val layer = activeLayer() ?: return false
        if (layer.isLocked || !layer.isVisible) return false

        when {
            settings.tool.isEyedropper -> return false
            settings.tool.isFill -> {
                captureFullLayerForUndo(layer)
                val color = withAlpha(settings.color.toArgbCompat(), settings.opacity)
                val xi = point.x.roundToInt()
                val yi = point.y.roundToInt()
                val boundary = compositeLayersAbove(layer.id)
                if (boundary != null) {
                    try {
                        StrokeRenderer.floodFillBoundedByOverlay(
                            layer.bitmap, boundary, xi, yi, color
                        )
                    } finally {
                        boundary.recycle()
                    }
                } else {
                    StrokeRenderer.floodFill(layer.bitmap, xi, yi, color)
                }
                commitPendingUndo()
                return true
            }
            else -> {
                captureStrokeUndo(layer, point, settings)
                activeStroke.clear()
                activeStroke.add(point)
                StrokeRenderer.drawStroke(layer.bitmap, listOf(point), settings)
                return true
            }
        }
    }

    fun continueStroke(point: StrokePoint, settings: BrushSettings) {
        val layer = activeLayer() ?: return
        if (settings.tool.isFill || settings.tool.isEyedropper) return
        if (activeStroke.isEmpty()) return
        activeStroke.add(point)
        val segment = activeStroke.takeLast(2)
        StrokeRenderer.drawStroke(layer.bitmap, segment, settings)
    }

    fun endStroke() {
        commitPendingUndo()
        activeStroke.clear()
    }

    fun eyedrop(x: Float, y: Float): Int? {
        val composite = composite()
        return try {
            StrokeRenderer.sampleColor(composite, x.roundToInt(), y.roundToInt())
        } finally {
            composite.recycle()
        }
    }

    fun undo() {
        val snapshot = undoStack.popUndo() ?: return
        val layer = _layers.find { it.id == snapshot.layerId } ?: run {
            snapshot.before.recycle()
            return
        }
        // Save current pixels so redo can put the stroke back
        val after = StrokeRenderer.copyRect(layer.bitmap, snapshot.dirtyRect)
        StrokeRenderer.restoreRect(layer.bitmap, snapshot.dirtyRect, snapshot.before)
        undoStack.pushRedo(
            UndoSnapshot(snapshot.layerId, Rect(snapshot.dirtyRect), after)
        )
        snapshot.before.recycle()
    }

    fun redo() {
        val snapshot = undoStack.popRedo() ?: return
        val layer = _layers.find { it.id == snapshot.layerId } ?: run {
            snapshot.before.recycle()
            return
        }
        // snapshot.before here holds the state we redo TO (post-edit pixels)
        val current = StrokeRenderer.copyRect(layer.bitmap, snapshot.dirtyRect)
        StrokeRenderer.restoreRect(layer.bitmap, snapshot.dirtyRect, snapshot.before)
        undoStack.pushUndoWithoutClearingRedo(
            UndoSnapshot(snapshot.layerId, Rect(snapshot.dirtyRect), current)
        )
        snapshot.before.recycle()
    }

    fun addLayer(): Layer? {
        if (_layers.size >= Layer.MAX_LAYERS) return null
        val layer = Layer.createEmpty("图层 ${_layers.size}", width, height)
        _layers.add(layer)
        activeLayerId = layer.id
        return layer
    }

    fun removeLayer(id: String): Boolean {
        val layer = _layers.find { it.id == id } ?: return false
        if (layer.isBackground || _layers.size <= 2) return false
        _layers.remove(layer)
        if (!layer.bitmap.isRecycled) layer.bitmap.recycle()
        if (activeLayerId == id) {
            activeLayerId = _layers.last { !it.isBackground }.id
        }
        return true
    }

    fun moveLayer(id: String, up: Boolean): Boolean {
        val index = _layers.indexOfFirst { it.id == id }
        if (index < 0) return false
        val layer = _layers[index]
        if (layer.isBackground) return false
        val target = if (up) index + 1 else index - 1
        if (target <= 0 || target >= _layers.size) return false
        _layers.removeAt(index)
        _layers.add(target, layer)
        return true
    }

    fun setLayerVisibility(id: String, visible: Boolean) {
        _layers.find { it.id == id }?.isVisible = visible
    }

    fun setLayerLocked(id: String, locked: Boolean) {
        val layer = _layers.find { it.id == id } ?: return
        if (layer.isBackground) {
            layer.isLocked = locked
        } else {
            layer.isLocked = locked
        }
    }

    fun setLayerOpacity(id: String, opacity: Float) {
        _layers.find { it.id == id }?.opacity = opacity.coerceIn(0f, 1f)
    }

    /**
     * Clears all unlocked non-background layers (keeps background & locked line art).
     * Each cleared layer is pushed to the undo stack.
     */
    fun clearDrawableContent(): Boolean {
        val targets = _layers.filter { !it.isBackground && !it.isLocked }
        if (targets.isEmpty()) return false
        targets.forEach { layer ->
            undoStack.push(
                UndoSnapshot(
                    layerId = layer.id,
                    dirtyRect = Rect(0, 0, width, height),
                    before = layer.copyBitmap()
                )
            )
            val canvas = Canvas(layer.bitmap)
            canvas.drawColor(Color.TRANSPARENT, android.graphics.PorterDuff.Mode.CLEAR)
        }
        ensureDrawableActiveLayer()
        return true
    }

    /** 将图片铺满背景层（居中裁剪），可撤销。 */
    fun setBackgroundImage(source: Bitmap, fillColor: Int = Color.WHITE): Boolean {
        val layer = _layers.firstOrNull { it.isBackground } ?: return false
        commitPendingUndo()
        undoStack.push(
            UndoSnapshot(
                layerId = layer.id,
                dirtyRect = Rect(0, 0, width, height),
                before = layer.copyBitmap()
            )
        )
        com.inkboard.app.util.ImageLoader.drawCover(layer.bitmap, source, fillColor)
        return true
    }

    /** 清除背景图，恢复为纯色底。 */
    fun clearBackground(color: Int = Color.WHITE): Boolean {
        val layer = _layers.firstOrNull { it.isBackground } ?: return false
        commitPendingUndo()
        undoStack.push(
            UndoSnapshot(
                layerId = layer.id,
                dirtyRect = Rect(0, 0, width, height),
                before = layer.copyBitmap()
            )
        )
        Canvas(layer.bitmap).drawColor(color)
        return true
    }

    fun composite(includeHidden: Boolean = false): Bitmap {
        val result = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(result)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        _layers.forEach { layer ->
            if (!includeHidden && !layer.isVisible) return@forEach
            paint.alpha = (layer.opacity * 255).toInt().coerceIn(0, 255)
            canvas.drawBitmap(layer.bitmap, 0f, 0f, paint)
        }
        return result
    }

    fun clearUndo() = undoStack.clear()

    private fun captureStrokeUndo(layer: Layer, point: StrokePoint, settings: BrushSettings) {
        val pad = (settings.size * settings.tool.sizeMultiplier + 24f).roundToInt()
        val rect = Rect(
            max(0, point.x.roundToInt() - pad),
            max(0, point.y.roundToInt() - pad),
            min(width, point.x.roundToInt() + pad),
            min(height, point.y.roundToInt() + pad)
        )
        // Expand pending rect as stroke grows — use full layer snapshot for reliability on first stroke point
        // For performance use expanding dirty region via full-layer copy for MVP simplicity on stroke start
        captureFullLayerForUndo(layer)
    }

    private fun captureFullLayerForUndo(layer: Layer) {
        pendingUndo?.before?.recycle()
        val rect = Rect(0, 0, width, height)
        pendingUndo = UndoSnapshot(
            layerId = layer.id,
            dirtyRect = rect,
            before = layer.copyBitmap()
        )
    }

    private fun commitPendingUndo() {
        pendingUndo?.let { undoStack.push(it) }
        pendingUndo = null
    }

    private fun androidx.compose.ui.graphics.Color.toArgbCompat(): Int {
        return android.graphics.Color.argb(
            (alpha * 255).roundToInt(),
            (red * 255).roundToInt(),
            (green * 255).roundToInt(),
            (blue * 255).roundToInt()
        )
    }

    private fun withAlpha(color: Int, opacity: Float): Int {
        val a = (opacity * 255).roundToInt().coerceIn(0, 255)
        return (color and 0x00FFFFFF) or (a shl 24)
    }
}
