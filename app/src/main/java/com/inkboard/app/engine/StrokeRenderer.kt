package com.inkboard.app.engine

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.graphics.Rect
import android.graphics.RectF
import com.inkboard.app.domain.brush.BrushSettings
import com.inkboard.app.domain.brush.BrushTool
import com.inkboard.app.domain.brush.StrokePoint
import kotlin.math.ceil
import kotlin.math.max
import kotlin.math.min
import androidx.compose.ui.graphics.toArgb

object StrokeRenderer {

    fun drawStroke(
        bitmap: Bitmap,
        points: List<StrokePoint>,
        settings: BrushSettings
    ): Rect {
        if (points.isEmpty()) return Rect()

        val canvas = Canvas(bitmap)
        val paint = createPaint(settings)
        val path = buildSmoothPath(points)
        val baseSize = settings.size * settings.tool.sizeMultiplier

        if (points.size == 1) {
            val p = points.first()
            val r = effectiveRadius(baseSize, p.pressure, settings)
            canvas.drawCircle(p.x, p.y, r, paint)
            return dirtyRectForPoints(points, r + 4f, bitmap.width, bitmap.height)
        }

        // Approximate pressure by segment width via stroking multiple short segments
        if (settings.pressureEnabled && settings.tool != BrushTool.ERASER) {
            drawPressureStroke(canvas, points, settings, paint)
        } else {
            paint.strokeWidth = baseSize
            canvas.drawPath(path, paint)
        }

        val pad = baseSize + 8f
        return dirtyRectForPoints(points, pad, bitmap.width, bitmap.height)
    }

    fun floodFill(bitmap: Bitmap, x: Int, y: Int, fillColor: Int, tolerance: Int = 32): Rect {
        if (x !in 0 until bitmap.width || y !in 0 until bitmap.height) return Rect()

        val width = bitmap.width
        val height = bitmap.height
        val pixels = IntArray(width * height)
        bitmap.getPixels(pixels, 0, width, 0, 0, width, height)

        val target = pixels[y * width + x]
        if (colorsClose(target, fillColor, 0)) return Rect()

        val stack = ArrayDeque<Pair<Int, Int>>()
        stack.add(x to y)
        var minX = x
        var maxX = x
        var minY = y
        var maxY = y

        while (stack.isNotEmpty()) {
            val (cx, cy) = stack.removeLast()
            val idx = cy * width + cx
            if (!colorsClose(pixels[idx], target, tolerance)) continue
            if (colorsClose(pixels[idx], fillColor, 0)) continue

            var left = cx
            var right = cx
            while (left > 0 && colorsClose(pixels[cy * width + left - 1], target, tolerance)) left--
            while (right < width - 1 && colorsClose(pixels[cy * width + right + 1], target, tolerance)) right++

            for (i in left..right) {
                pixels[cy * width + i] = fillColor
                minX = min(minX, i)
                maxX = max(maxX, i)
                minY = min(minY, cy)
                maxY = max(maxY, cy)
                if (cy > 0 && colorsClose(pixels[(cy - 1) * width + i], target, tolerance)) {
                    stack.add(i to cy - 1)
                }
                if (cy < height - 1 && colorsClose(pixels[(cy + 1) * width + i], target, tolerance)) {
                    stack.add(i to cy + 1)
                }
            }
        }

        bitmap.setPixels(pixels, 0, width, 0, 0, width, height)
        return Rect(minX, minY, maxX + 1, maxY + 1)
    }

    /**
     * Flood-fill [target] using opaque pixels in [boundary] (e.g. line art) as walls.
     * Used by coloring lessons so fill stays inside shapes on a transparent paint layer.
     */
    fun floodFillBoundedByOverlay(
        target: Bitmap,
        boundary: Bitmap,
        x: Int,
        y: Int,
        fillColor: Int
    ): Rect {
        if (x !in 0 until target.width || y !in 0 until target.height) return Rect()
        if (boundary.width != target.width || boundary.height != target.height) {
            return floodFill(target, x, y, fillColor)
        }
        if (isInk(boundary.getPixel(x, y))) return Rect()

        val width = target.width
        val height = target.height
        val pixels = IntArray(width * height)
        val walls = IntArray(width * height)
        target.getPixels(pixels, 0, width, 0, 0, width, height)
        boundary.getPixels(walls, 0, width, 0, 0, width, height)

        val start = pixels[y * width + x]
        if (colorsClose(start, fillColor, 0)) return Rect()

        val visited = BooleanArray(width * height)
        val stack = ArrayDeque<Pair<Int, Int>>()
        stack.add(x to y)
        var minX = x
        var maxX = x
        var minY = y
        var maxY = y

        while (stack.isNotEmpty()) {
            val (cx, cy) = stack.removeLast()
            val idx = cy * width + cx
            if (visited[idx]) continue
            if (isInk(walls[idx])) continue
            if (!colorsClose(pixels[idx], start, 40)) continue
            visited[idx] = true

            var left = cx
            var right = cx
            while (left > 0) {
                val i = cy * width + left - 1
                if (visited[i] || isInk(walls[i]) || !colorsClose(pixels[i], start, 40)) break
                left--
            }
            while (right < width - 1) {
                val i = cy * width + right + 1
                if (visited[i] || isInk(walls[i]) || !colorsClose(pixels[i], start, 40)) break
                right++
            }

            for (i in left..right) {
                val p = cy * width + i
                visited[p] = true
                pixels[p] = fillColor
                minX = min(minX, i)
                maxX = max(maxX, i)
                minY = min(minY, cy)
                maxY = max(maxY, cy)
                if (cy > 0) stack.add(i to cy - 1)
                if (cy < height - 1) stack.add(i to cy + 1)
            }
        }

        target.setPixels(pixels, 0, width, 0, 0, width, height)
        return Rect(minX, minY, maxX + 1, maxY + 1)
    }

    private fun isInk(color: Int): Boolean {
        val a = Color.alpha(color)
        if (a < 40) return false
        val lum = (Color.red(color) + Color.green(color) + Color.blue(color)) / 3
        return lum < 210
    }

    fun sampleColor(bitmap: Bitmap, x: Int, y: Int): Int? {
        if (x !in 0 until bitmap.width || y !in 0 until bitmap.height) return null
        return bitmap.getPixel(x, y)
    }

    private fun drawPressureStroke(
        canvas: Canvas,
        points: List<StrokePoint>,
        settings: BrushSettings,
        paint: Paint
    ) {
        val baseSize = settings.size * settings.tool.sizeMultiplier
        for (i in 1 until points.size) {
            val a = points[i - 1]
            val b = points[i]
            val pressure = ((a.pressure + b.pressure) / 2f).coerceIn(0.15f, 1f)
            paint.strokeWidth = effectiveRadius(baseSize, pressure, settings) * 2f
            canvas.drawLine(a.x, a.y, b.x, b.y, paint)
        }
    }

    private fun effectiveRadius(baseSize: Float, pressure: Float, settings: BrushSettings): Float {
        val p = if (settings.pressureEnabled) pressure.coerceIn(0.15f, 1f) else 1f
        return (baseSize * p) / 2f
    }

    private fun createPaint(settings: BrushSettings): Paint {
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
            strokeWidth = settings.size * settings.tool.sizeMultiplier
        }
        // Must bake alpha into color: Paint.setColor() overwrites Paint.alpha.
        val alpha = (settings.opacity * settings.tool.opacityMultiplier * 255)
            .toInt()
            .coerceIn(1, 255)
        val strokeColor = withOpacity(settings.color.toArgb(), alpha)

        when (settings.tool) {
            BrushTool.ERASER -> {
                paint.xfermode = PorterDuffXfermode(PorterDuff.Mode.CLEAR)
                paint.color = Color.TRANSPARENT
            }
            BrushTool.WATERCOLOR -> {
                paint.color = strokeColor
                paint.maskFilter = android.graphics.BlurMaskFilter(
                    max(1.5f, settings.size * 0.25f),
                    android.graphics.BlurMaskFilter.Blur.NORMAL
                )
            }
            BrushTool.MARKER -> {
                paint.color = strokeColor
                paint.strokeCap = Paint.Cap.SQUARE
            }
            else -> {
                paint.color = strokeColor
            }
        }
        return paint
    }

    private fun withOpacity(argb: Int, alpha: Int): Int {
        return Color.argb(alpha, Color.red(argb), Color.green(argb), Color.blue(argb))
    }

    private fun buildSmoothPath(points: List<StrokePoint>): Path {
        val path = Path()
        if (points.isEmpty()) return path
        path.moveTo(points[0].x, points[0].y)
        if (points.size == 1) return path

        for (i in 1 until points.size) {
            val prev = points[i - 1]
            val curr = points[i]
            val midX = (prev.x + curr.x) / 2f
            val midY = (prev.y + curr.y) / 2f
            path.quadTo(prev.x, prev.y, midX, midY)
        }
        val last = points.last()
        path.lineTo(last.x, last.y)
        return path
    }

    private fun dirtyRectForPoints(
        points: List<StrokePoint>,
        pad: Float,
        width: Int,
        height: Int
    ): Rect {
        var minX = Float.MAX_VALUE
        var minY = Float.MAX_VALUE
        var maxX = Float.MIN_VALUE
        var maxY = Float.MIN_VALUE
        points.forEach {
            minX = min(minX, it.x)
            minY = min(minY, it.y)
            maxX = max(maxX, it.x)
            maxY = max(maxY, it.y)
        }
        val rectF = RectF(minX - pad, minY - pad, maxX + pad, maxY + pad)
        val rect = Rect()
        rectF.roundOut(rect)
        rect.left = rect.left.coerceIn(0, width)
        rect.top = rect.top.coerceIn(0, height)
        rect.right = rect.right.coerceIn(0, width)
        rect.bottom = rect.bottom.coerceIn(0, height)
        return rect
    }

    private fun colorsClose(a: Int, b: Int, tolerance: Int): Boolean {
        if (tolerance == 0) return a == b
        val ar = Color.red(a)
        val ag = Color.green(a)
        val ab = Color.blue(a)
        val aa = Color.alpha(a)
        val br = Color.red(b)
        val bg = Color.green(b)
        val bb = Color.blue(b)
        val ba = Color.alpha(b)
        return kotlin.math.abs(ar - br) <= tolerance &&
            kotlin.math.abs(ag - bg) <= tolerance &&
            kotlin.math.abs(ab - bb) <= tolerance &&
            kotlin.math.abs(aa - ba) <= tolerance
    }

    fun copyRect(source: Bitmap, rect: Rect): Bitmap {
        val w = max(1, rect.width())
        val h = max(1, rect.height())
        val safe = Rect(
            rect.left.coerceIn(0, source.width),
            rect.top.coerceIn(0, source.height),
            rect.right.coerceIn(0, source.width),
            rect.bottom.coerceIn(0, source.height)
        )
        if (safe.width() <= 0 || safe.height() <= 0) {
            return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888)
        }
        return Bitmap.createBitmap(source, safe.left, safe.top, safe.width(), safe.height())
    }

    fun restoreRect(target: Bitmap, rect: Rect, snapshot: Bitmap) {
        val canvas = Canvas(target)
        // SRC replaces pixels (including alpha). SRC_OVER cannot erase strokes on transparent layers.
        val paint = Paint(Paint.FILTER_BITMAP_FLAG).apply {
            xfermode = PorterDuffXfermode(PorterDuff.Mode.SRC)
        }
        canvas.drawBitmap(snapshot, rect.left.toFloat(), rect.top.toFloat(), paint)
    }
}
