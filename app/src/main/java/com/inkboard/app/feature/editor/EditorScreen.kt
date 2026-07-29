package com.inkboard.app.feature.editor

import android.app.Application
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Colorize
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FormatColorFill
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.ImageNotSupported
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Redo
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Undo
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.lifecycle.viewmodel.compose.viewModel
import com.inkboard.app.domain.brush.BrushTool
import com.inkboard.app.domain.lesson.LessonType
import com.inkboard.app.engine.DrawingSurface
import com.inkboard.app.feature.theme.InkGreen
import com.inkboard.app.feature.theme.InkMuted
import com.inkboard.app.feature.theme.PanelBg
import com.inkboard.app.feature.theme.Paper

@Composable
fun EditorScreen(
    projectId: String,
    lessonId: String?,
    onBack: () -> Unit
) {
    val app = LocalContext.current.applicationContext as Application
    val vm: EditorViewModel = viewModel(
        factory = EditorViewModel.factory(app, projectId, lessonId)
    )
    val snackbar = remember { SnackbarHostState() }
    var showRename by remember { mutableStateOf(false) }
    var showClearConfirm by remember { mutableStateOf(false) }
    val landscape = LocalConfiguration.current.screenWidthDp >
        LocalConfiguration.current.screenHeightDp
    val pickBackground = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) vm.setBackgroundFromUri(uri)
    }

    LaunchedEffect(vm.message) {
        val msg = vm.message
        if (msg != null) {
            snackbar.showSnackbar(msg)
            vm.consumeMessage()
        }
    }

    Box(
        Modifier
            .fillMaxSize()
            .background(Paper)
    ) {
        Column(Modifier.fillMaxSize()) {
            EditorTopBar(
                title = vm.projectName,
                canUndo = vm.canUndo,
                canRedo = vm.canRedo,
                onBack = {
                    vm.save(silent = true)
                    onBack()
                },
                onUndo = vm::undo,
                onRedo = vm::redo,
                onClear = { showClearConfirm = true },
                onLoadBackground = { pickBackground.launch(
                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                ) },
                onClearBackground = vm::clearBackgroundImage,
                onSave = { vm.save() },
                onExport = vm::export,
                onRename = { showRename = true }
            )

            val lesson = vm.lesson
            if (lesson != null) {
                LessonBanner(
                    lessonTitle = lesson.title,
                    type = lesson.type,
                    stepIndex = vm.lessonStep,
                    stepCount = lesson.steps.size.coerceAtLeast(1),
                    stepHint = lesson.steps.getOrNull(vm.lessonStep)?.hint
                        ?: lesson.description,
                    showReference = vm.showReference,
                    onToggleReference = { vm.updateShowReference(!vm.showReference) },
                    onPrev = vm::prevLessonStep,
                    onNext = vm::nextLessonStep
                )
            }

            if (landscape) {
                Row(
                    Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    ToolRail(
                        selected = vm.brush.tool,
                        onSelect = vm::onToolSelected,
                        compact = true,
                        panelModifier = Modifier
                            .fillMaxHeight()
                            .width(56.dp)
                            .zIndex(2f)
                            .background(PanelBg)
                    )
                    Box(
                        Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .zIndex(0f)
                            .clipToBounds()
                    ) {
                        EditorCanvas(vm)
                    }
                    SidePanel(
                        vm = vm,
                        panelModifier = Modifier
                            .fillMaxHeight()
                            .width(168.dp)
                            .zIndex(2f)
                            .background(PanelBg),
                        horizontal = false,
                        onLoadBackground = {
                            pickBackground.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        },
                        onClearBackground = vm::clearBackgroundImage
                    )
                }
            } else {
                Box(
                    Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .clipToBounds()
                ) {
                    EditorCanvas(vm)
                }
                Row(
                    Modifier
                        .fillMaxWidth()
                        .zIndex(2f)
                        .background(PanelBg)
                        .padding(horizontal = 4.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    BrushTool.entries.forEach { tool ->
                        ToolIcon(
                            tool = tool,
                            selected = vm.brush.tool == tool,
                            onClick = { vm.onToolSelected(tool) },
                            compact = true
                        )
                    }
                }
                SidePanel(
                    vm = vm,
                    panelModifier = Modifier
                        .fillMaxWidth()
                        .height(168.dp)
                        .zIndex(2f)
                        .background(PanelBg),
                    horizontal = true,
                    onLoadBackground = {
                        pickBackground.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )
                    },
                    onClearBackground = vm::clearBackgroundImage
                )
            }
        }

        SnackbarHost(
            hostState = snackbar,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
        )
    }

    if (showRename) {
        var text by remember { mutableStateOf(vm.projectName) }
        AlertDialog(
            onDismissRequest = { showRename = false },
            title = { Text("重命名画板") },
            text = {
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    singleLine = true
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        vm.rename(text)
                        showRename = false
                    }
                ) { Text("确定") }
            },
            dismissButton = {
                TextButton(onClick = { showRename = false }) { Text("取消") }
            }
        )
    }

    if (showClearConfirm) {
        AlertDialog(
            onDismissRequest = { showClearConfirm = false },
            title = { Text("清除画板") },
            text = { Text("将清空所有可绘制图层上的内容（背景和锁定线稿会保留）。可用撤销恢复。") },
            confirmButton = {
                TextButton(
                    onClick = {
                        vm.clearCanvas()
                        showClearConfirm = false
                    }
                ) { Text("清除") }
            },
            dismissButton = {
                TextButton(onClick = { showClearConfirm = false }) { Text("取消") }
            }
        )
    }
}

@Composable
private fun EditorCanvas(vm: EditorViewModel) {
    val doc = vm.document
    if (doc == null || vm.isLoading) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("正在打开画板…", color = InkMuted)
        }
    } else {
        DrawingSurface(
            document = doc,
            revision = vm.revision,
            referenceBitmap = vm.referenceBitmap,
            showReference = vm.showReference,
            onBegin = vm::beginStroke,
            onMove = vm::continueStroke,
            onEnd = vm::endStroke,
            modifier = Modifier
                .fillMaxSize()
                .padding(2.dp)
        )
    }
}

@Composable
private fun EditorTopBar(
    title: String,
    canUndo: Boolean,
    canRedo: Boolean,
    onBack: () -> Unit,
    onUndo: () -> Unit,
    onRedo: () -> Unit,
    onClear: () -> Unit,
    onLoadBackground: () -> Unit,
    onClearBackground: () -> Unit,
    onSave: () -> Unit,
    onExport: () -> Unit,
    onRename: () -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth()
            .background(PanelBg)
            .height(44.dp)
            .padding(horizontal = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBack, modifier = Modifier.size(40.dp)) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "返回")
        }
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            maxLines = 1,
            modifier = Modifier
                .weight(1f)
                .clickable(onClick = onRename)
        )
        IconButton(onClick = onUndo, enabled = canUndo, modifier = Modifier.size(40.dp)) {
            Icon(Icons.Default.Undo, contentDescription = "撤销")
        }
        IconButton(onClick = onRedo, enabled = canRedo, modifier = Modifier.size(40.dp)) {
            Icon(Icons.Default.Redo, contentDescription = "重做")
        }
        IconButton(onClick = onClear, modifier = Modifier.size(40.dp)) {
            Icon(Icons.Default.DeleteSweep, contentDescription = "清除笔画")
        }
        IconButton(onClick = onLoadBackground, modifier = Modifier.size(40.dp)) {
            Icon(Icons.Default.Image, contentDescription = "加载背景图")
        }
        IconButton(onClick = onClearBackground, modifier = Modifier.size(40.dp)) {
            Icon(Icons.Default.ImageNotSupported, contentDescription = "清除背景图")
        }
        IconButton(onClick = onSave, modifier = Modifier.size(40.dp)) {
            Icon(Icons.Default.Save, contentDescription = "保存")
        }
        IconButton(onClick = onExport, modifier = Modifier.size(40.dp)) {
            Icon(Icons.Default.Share, contentDescription = "导出")
        }
        IconButton(onClick = onRename, modifier = Modifier.size(40.dp)) {
            Icon(Icons.Default.Edit, contentDescription = "重命名")
        }
    }
}

@Composable
private fun LessonBanner(
    lessonTitle: String,
    type: LessonType,
    stepIndex: Int,
    stepCount: Int,
    stepHint: String,
    showReference: Boolean,
    onToggleReference: () -> Unit,
    onPrev: () -> Unit,
    onNext: () -> Unit
) {
    Column(
        Modifier
            .fillMaxWidth()
            .background(Color(0xFFFFD9DE))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "学堂 · $lessonTitle",
                style = MaterialTheme.typography.labelLarge,
                color = InkGreen,
                maxLines = 1,
                modifier = Modifier.weight(1f)
            )
            if (type != LessonType.COLORING) {
                TextButton(onClick = onToggleReference) {
                    Text(if (showReference) "隐藏参考" else "显示参考")
                }
            }
            if (type == LessonType.STEP_BY_STEP) {
                TextButton(onClick = onPrev, enabled = stepIndex > 0) { Text("上一步") }
                Text(
                    " ${stepIndex + 1}/$stepCount ",
                    style = MaterialTheme.typography.labelLarge
                )
                TextButton(onClick = onNext) { Text("下一步") }
            }
        }
        Text(
            text = stepHint,
            style = MaterialTheme.typography.bodySmall,
            maxLines = 1
        )
    }
}

@Composable
private fun ToolRail(
    selected: BrushTool,
    onSelect: (BrushTool) -> Unit,
    panelModifier: Modifier = Modifier,
    compact: Boolean = false
) {
    Column(
        panelModifier
            .padding(vertical = 4.dp, horizontal = 2.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        BrushTool.entries.forEach { tool ->
            ToolIcon(
                tool = tool,
                selected = selected == tool,
                onClick = { onSelect(tool) },
                compact = compact
            )
        }
    }
}

@Composable
private fun ToolIcon(
    tool: BrushTool,
    selected: Boolean,
    onClick: () -> Unit,
    compact: Boolean = false
) {
    val bg = if (selected) InkGreen.copy(alpha = 0.2f) else Color.Transparent
    val boxSize = if (compact) 44.dp else 56.dp
    val iconSize = if (compact) 22.dp else 28.dp
    Box(
        Modifier
            .size(boxSize)
            .clip(RoundedCornerShape(10.dp))
            .background(bg)
            .border(
                width = if (selected) 2.dp else 1.dp,
                color = if (selected) InkGreen else Color(0xFFE8C4B8),
                shape = RoundedCornerShape(10.dp)
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = tool.icon(),
            contentDescription = tool.displayName,
            tint = if (selected) InkGreen else Color(0xFF2A2622),
            modifier = Modifier.size(iconSize)
        )
    }
}

private fun BrushTool.icon(): ImageVector = when (this) {
    BrushTool.PENCIL -> Icons.Default.Edit
    BrushTool.MARKER -> Icons.Default.Brush
    BrushTool.WATERCOLOR -> Icons.Default.WaterDrop
    BrushTool.ERASER -> Icons.Default.Delete
    BrushTool.FILL -> Icons.Default.FormatColorFill
    BrushTool.EYEDROPPER -> Icons.Default.Colorize
}

@Composable
private fun SidePanel(
    vm: EditorViewModel,
    panelModifier: Modifier = Modifier,
    horizontal: Boolean = false,
    onLoadBackground: () -> Unit,
    onClearBackground: () -> Unit
) {
    if (horizontal) {
        Row(
            panelModifier.padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Column(Modifier.weight(1f)) {
                Text("画笔", style = MaterialTheme.typography.labelLarge)
                Text("粗细 ${vm.brush.size.toInt()}", style = MaterialTheme.typography.bodySmall)
                Slider(
                    value = vm.brush.size,
                    onValueChange = vm::onSizeChanged,
                    valueRange = 2f..80f
                )
                Text(
                    "笔迹透明 ${(vm.brush.opacity * 100).toInt()}%",
                    style = MaterialTheme.typography.bodySmall
                )
                Slider(
                    value = vm.brush.opacity,
                    onValueChange = vm::onOpacityChanged,
                    valueRange = 0.05f..1f
                )
                ColorPaletteSection(
                    current = vm.brush.color,
                    recent = vm.recentColors,
                    custom = vm.customColors,
                    onSelect = vm::onColorSelected,
                    onAddCustom = vm::addCustomColor
                )
            }
            Column(
                Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                Text("背景", style = MaterialTheme.typography.labelLarge)
                Row {
                    TextButton(onClick = onLoadBackground) { Text("选图") }
                    TextButton(onClick = onClearBackground) { Text("清除") }
                }
                Text("图层", style = MaterialTheme.typography.labelLarge)
                LayerList(vm)
            }
        }
    } else {
        Column(
            panelModifier
                .padding(8.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text("画笔", style = MaterialTheme.typography.labelLarge)
            Text("粗细 ${vm.brush.size.toInt()}", style = MaterialTheme.typography.bodySmall)
            Slider(
                value = vm.brush.size,
                onValueChange = vm::onSizeChanged,
                valueRange = 2f..80f
            )
            Text(
                "笔迹透明 ${(vm.brush.opacity * 100).toInt()}%",
                style = MaterialTheme.typography.bodySmall
            )
            Slider(
                value = vm.brush.opacity,
                onValueChange = vm::onOpacityChanged,
                valueRange = 0.05f..1f
            )
            Text("颜色", style = MaterialTheme.typography.labelLarge)
            ColorPaletteSection(
                current = vm.brush.color,
                recent = vm.recentColors,
                custom = vm.customColors,
                onSelect = vm::onColorSelected,
                onAddCustom = vm::addCustomColor
            )
            Spacer(Modifier.height(6.dp))
            Text("背景", style = MaterialTheme.typography.labelLarge)
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = onLoadBackground) { Text("选图") }
                TextButton(onClick = onClearBackground) { Text("清除背景") }
            }
            Spacer(Modifier.height(6.dp))
            Text("图层", style = MaterialTheme.typography.labelLarge)
            LayerList(vm)
        }
    }
}

@Composable
private fun LayerList(vm: EditorViewModel) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row {
            IconButton(onClick = vm::addLayer) {
                Icon(Icons.Default.Add, contentDescription = "新建图层")
            }
            Text(
                "最多 5 层",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.align(Alignment.CenterVertically)
            )
        }
        vm.layerUi.forEach { layer ->
            Row(
                Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        if (layer.isActive) InkGreen.copy(0.15f) else Color.Transparent
                    )
                    .clickable { vm.selectLayer(layer.id) }
                    .padding(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { vm.toggleVisibility(layer.id) },
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        if (layer.isVisible) Icons.Default.Visibility
                        else Icons.Default.VisibilityOff,
                        contentDescription = null
                    )
                }
                IconButton(
                    onClick = { vm.toggleLock(layer.id) },
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        if (layer.isLocked) Icons.Default.Lock else Icons.Default.LockOpen,
                        contentDescription = null
                    )
                }
                Text(
                    layer.name,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.bodyLarge
                )
                if (!layer.isBackground) {
                    TextButton(onClick = { vm.moveLayer(layer.id, true) }) { Text("↑") }
                    TextButton(onClick = { vm.moveLayer(layer.id, false) }) { Text("↓") }
                    IconButton(
                        onClick = { vm.removeLayer(layer.id) },
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(Icons.Default.Delete, contentDescription = "删除图层")
                    }
                }
            }
        }
    }
}
