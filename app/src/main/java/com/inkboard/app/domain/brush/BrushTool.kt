package com.inkboard.app.domain.brush

import androidx.compose.ui.graphics.Color

enum class BrushTool(
    val displayName: String,
    val baseHardness: Float,
    val opacityMultiplier: Float,
    val sizeMultiplier: Float,
    val isEraser: Boolean = false,
    val isFill: Boolean = false,
    val isEyedropper: Boolean = false
) {
    PENCIL("铅笔", 0.85f, 0.9f, 0.7f),
    MARKER("马克笔", 1f, 0.75f, 1.2f),
    WATERCOLOR("水彩笔", 0.35f, 0.45f, 1.4f),
    ERASER("橡皮擦", 1f, 1f, 1.3f, isEraser = true),
    FILL("填充桶", 1f, 1f, 1f, isFill = true),
    EYEDROPPER("取色", 1f, 1f, 1f, isEyedropper = true)
}

data class BrushSettings(
    val tool: BrushTool = BrushTool.PENCIL,
    val color: Color = Color(0xFF2A2622),
    val size: Float = 12f,
    val opacity: Float = 1f,
    val pressureEnabled: Boolean = true
)

data class StrokePoint(
    val x: Float,
    val y: Float,
    val pressure: Float = 1f,
    val timestamp: Long = System.currentTimeMillis()
)
