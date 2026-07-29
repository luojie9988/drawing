package com.inkboard.app.engine

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas as AndroidCanvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.viewinterop.AndroidView
import android.view.ViewOutlineProvider
import com.inkboard.app.domain.canvas.DrawingDocument
import kotlin.math.max
import kotlin.math.min

/**
 * Live-inking surface. Uses a platform [View] so each stroke segment can
 * [View.invalidate] immediately — Compose graphicsLayer would cache frames
 * and only show the stroke after the finger lifts.
 */
@Composable
fun DrawingSurface(
    document: DrawingDocument,
    revision: Int,
    referenceBitmap: Bitmap?,
    showReference: Boolean,
    onBegin: (x: Float, y: Float, pressure: Float) -> Unit,
    onMove: (x: Float, y: Float, pressure: Float) -> Unit,
    onEnd: () -> Unit,
    modifier: Modifier = Modifier
) {
    var scale by remember { mutableFloatStateOf(1f) }
    var offsetX by remember { mutableFloatStateOf(0f) }
    var offsetY by remember { mutableFloatStateOf(0f) }

    Box(
        modifier = modifier
            .background(Color(0xFFE5DDD0))
            .clipToBounds()
    ) {
        AndroidView(
            factory = { context ->
                InkCanvasView(context).apply {
                    // Keep zoomed ink inside this view; do not spill over side panels.
                    clipToOutline = true
                    outlineProvider = ViewOutlineProvider.BOUNDS
                }
            },
            update = { view ->
                view.document = document
                view.referenceBitmap = referenceBitmap
                view.showReference = showReference
                view.viewScale = scale
                view.panX = offsetX
                view.panY = offsetY
                view.onBegin = onBegin
                view.onMove = onMove
                view.onEnd = onEnd
                view.onTransformChanged = { s, x, y ->
                    scale = s
                    offsetX = x
                    offsetY = y
                }
                view.revision = revision
                view.invalidate()
            },
            modifier = Modifier
                .fillMaxSize()
                .clipToBounds()
        )
    }
}

@SuppressLint("ViewConstructor")
private class InkCanvasView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    var document: DrawingDocument? = null
    var referenceBitmap: Bitmap? = null
    var showReference: Boolean = true
    var viewScale: Float = 1f
    var panX: Float = 0f
    var panY: Float = 0f
    var revision: Int = 0

    var onBegin: (x: Float, y: Float, pressure: Float) -> Unit = { _, _, _ -> }
    var onMove: (x: Float, y: Float, pressure: Float) -> Unit = { _, _, _ -> }
    var onEnd: () -> Unit = {}
    var onTransformChanged: (scale: Float, panX: Float, panY: Float) -> Unit = { _, _, _ -> }

    private val layerPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private var drawing = false
    private var lastPan: Offset? = null
    private var lastPinchDistance = 0f

    override fun onDraw(canvas: AndroidCanvas) {
        val doc = document ?: return
        // Hard clip so pan/zoom never paints outside the board host view.
        canvas.save()
        canvas.clipRect(0f, 0f, width.toFloat(), height.toFloat())

        val fit = fitScale(doc.width, doc.height, width.toFloat(), height.toFloat())
        val drawW = doc.width * fit
        val drawH = doc.height * fit
        val left = (width - drawW) / 2f
        val top = (height - drawH) / 2f

        canvas.save()
        canvas.translate(panX, panY)
        canvas.scale(viewScale, viewScale, width / 2f, height / 2f)
        canvas.translate(left, top)
        canvas.scale(fit, fit)

        doc.layers.forEach { layer ->
            if (!layer.isVisible) return@forEach
            layerPaint.alpha = (layer.opacity * 255).toInt().coerceIn(0, 255)
            canvas.drawBitmap(layer.bitmap, 0f, 0f, layerPaint)
        }
        val reference = referenceBitmap
        if (showReference && reference != null && !reference.isRecycled) {
            layerPaint.alpha = 150
            canvas.drawBitmap(reference, 0f, 0f, layerPaint)
        }
        canvas.restore()
        canvas.restore()
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        val doc = document ?: return false
        when (event.pointerCount) {
            1 -> {
                if (!drawing && event.actionMasked != MotionEvent.ACTION_DOWN) {
                    return false
                }
                val pressure = pressureOf(event, 0)
                when (event.actionMasked) {
                    MotionEvent.ACTION_DOWN -> {
                        drawing = true
                        val p = toCanvas(event.x, event.y, doc)
                        onBegin(p.x, p.y, pressure)
                        invalidate()
                    }
                    MotionEvent.ACTION_MOVE -> {
                        if (!drawing) return true
                        for (h in 0 until event.historySize) {
                            val p = toCanvas(
                                event.getHistoricalX(h),
                                event.getHistoricalY(h),
                                doc
                            )
                            val hp = event.getHistoricalPressure(h)
                                .takeIf { it > 0f }?.coerceIn(0.1f, 1f) ?: pressure
                            onMove(p.x, p.y, hp)
                        }
                        val p = toCanvas(event.x, event.y, doc)
                        onMove(p.x, p.y, pressure)
                        // Immediate live ink — do not wait for Compose recomposition
                        invalidate()
                    }
                    MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                        if (drawing) onEnd()
                        drawing = false
                        invalidate()
                    }
                }
                return true
            }
            2 -> {
                drawing = false
                val d = pinchDistance(event)
                val mid = pinchMid(event)
                when (event.actionMasked) {
                    MotionEvent.ACTION_POINTER_DOWN -> {
                        lastPinchDistance = d
                        lastPan = mid
                    }
                    MotionEvent.ACTION_MOVE -> {
                        var newScale = viewScale
                        var newPanX = panX
                        var newPanY = panY
                        if (lastPinchDistance > 0f) {
                            newScale = (viewScale * (d / lastPinchDistance)).coerceIn(0.35f, 5f)
                        }
                        lastPan?.let { prev ->
                            newPanX += mid.x - prev.x
                            newPanY += mid.y - prev.y
                        }
                        viewScale = newScale
                        panX = newPanX
                        panY = newPanY
                        lastPinchDistance = d
                        lastPan = mid
                        onTransformChanged(newScale, newPanX, newPanY)
                        invalidate()
                    }
                    MotionEvent.ACTION_POINTER_UP, MotionEvent.ACTION_UP -> {
                        lastPinchDistance = 0f
                        lastPan = null
                    }
                }
                return true
            }
            else -> return false
        }
    }

    private fun toCanvas(x: Float, y: Float, doc: DrawingDocument): Offset {
        return screenToCanvas(
            x, y,
            IntSize(width, height),
            doc,
            viewScale, panX, panY
        )
    }

    private fun pressureOf(event: MotionEvent, index: Int): Float {
        return if (event.getToolType(index) == MotionEvent.TOOL_TYPE_STYLUS) {
            event.getPressure(index).coerceIn(0.1f, 1f)
        } else {
            event.getPressure(index).takeIf { it > 0f }?.coerceIn(0.35f, 1f) ?: 0.85f
        }
    }
}

private fun fitScale(docW: Int, docH: Int, viewW: Float, viewH: Float): Float {
    if (docW == 0 || docH == 0 || viewW == 0f || viewH == 0f) return 1f
    return min(viewW / docW, viewH / docH)
}

private fun screenToCanvas(
    x: Float,
    y: Float,
    viewSize: IntSize,
    document: DrawingDocument,
    scale: Float,
    offsetX: Float,
    offsetY: Float
): Offset {
    val cx = viewSize.width / 2f
    val cy = viewSize.height / 2f
    val unPanX = x - offsetX
    val unPanY = y - offsetY
    val localX = (unPanX - cx) / scale + cx
    val localY = (unPanY - cy) / scale + cy
    val fit = fitScale(
        document.width,
        document.height,
        viewSize.width.toFloat(),
        viewSize.height.toFloat()
    )
    val drawW = document.width * fit
    val drawH = document.height * fit
    val left = (viewSize.width - drawW) / 2f
    val top = (viewSize.height - drawH) / 2f
    val canvasX = ((localX - left) / fit).coerceIn(0f, document.width.toFloat() - 0.01f)
    val canvasY = ((localY - top) / fit).coerceIn(0f, document.height.toFloat() - 0.01f)
    return Offset(canvasX, canvasY)
}

private fun pinchDistance(event: MotionEvent): Float {
    val dx = event.getX(0) - event.getX(1)
    val dy = event.getY(0) - event.getY(1)
    return max(1f, kotlin.math.hypot(dx.toDouble(), dy.toDouble()).toFloat())
}

private fun pinchMid(event: MotionEvent): Offset {
    return Offset(
        (event.getX(0) + event.getX(1)) / 2f,
        (event.getY(0) + event.getY(1)) / 2f
    )
}
