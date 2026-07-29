package com.inkboard.app.data.lesson

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

/**
 * Generates simple line-art / reference bitmaps for built-in lessons
 * so the app ships without external image assets.
 */
object LineArtGenerator {

    fun create(assetKey: String, width: Int, height: Int, asReference: Boolean = false): Bitmap {
        LessonImageStore.load(assetKey, width, height, asReference)?.let { return it }

        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        // Transparent background so coloring layers underneath remain visible.
        canvas.drawColor(Color.TRANSPARENT)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            // 涂色本风格：稍粗、均匀的黑色描边
            strokeWidth = (width / 88f).coerceIn(3.5f, 14f)
            color = if (asReference) Color.argb(150, 70, 85, 120) else Color.rgb(28, 28, 32)
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
        }
        when {
            SketchLineArt.tryDraw(assetKey, canvas, width, height, paint, asReference) -> Unit
            CharacterLineArt.tryDraw(assetKey, canvas, width, height, paint) -> Unit
            assetKey.startsWith("balloon") -> drawBalloon(canvas, width, height, paint)
            assetKey.startsWith("house") -> drawHouse(canvas, width, height, paint)
            assetKey.startsWith("circle") -> drawCircleGuide(canvas, width, height, paint)
            assetKey.startsWith("cat") -> drawCat(canvas, width, height, paint)
            assetKey.startsWith("fish") -> drawFish(canvas, width, height, paint, assetKey)
            assetKey.startsWith("tree") -> drawTree(canvas, width, height, paint, assetKey)
            assetKey.startsWith("flower") -> drawFlower(canvas, width, height, paint)
            assetKey.startsWith("sun") -> drawSun(canvas, width, height, paint, assetKey)
            assetKey.startsWith("car") -> drawCar(canvas, width, height, paint, assetKey)
            assetKey.startsWith("castle") -> drawCastle(canvas, width, height, paint)
            assetKey.startsWith("robot") -> drawRobot(canvas, width, height, paint)
            assetKey.startsWith("star") -> drawStarGuide(canvas, width, height, paint)
            assetKey.startsWith("bird") -> drawBird(canvas, width, height, paint)
            assetKey.startsWith("wave") -> drawWaveGuide(canvas, width, height, paint)
            assetKey.startsWith("boat") -> drawBoat(canvas, width, height, paint, assetKey)
            assetKey.startsWith("butterfly") -> drawButterfly(canvas, width, height, paint, assetKey)
            assetKey.startsWith("city") -> drawCity(canvas, width, height, paint)
            assetKey.startsWith("dragon") -> drawDragon(canvas, width, height, paint, assetKey)
            assetKey.startsWith("face") -> drawFace(canvas, width, height, paint, assetKey)
            assetKey.startsWith("landscape") -> drawLandscape(canvas, width, height, paint, assetKey)
            assetKey.startsWith("owl") -> drawOwl(canvas, width, height, paint, assetKey)
            else -> drawCircleGuide(canvas, width, height, paint)
        }
        return bitmap
    }

    /** 0 = full artwork; otherwise cumulative step index starting at 1. */
    private fun stepOf(key: String): Int {
        val match = Regex("step(\\d+)$").find(key) ?: return 0
        return match.groupValues[1].toIntOrNull() ?: 0
    }

    private fun include(step: Int, from: Int): Boolean = step == 0 || step >= from

    private fun drawBalloon(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        // rounder balloon with highlight
        canvas.drawOval(RectF(cx - w * 0.18f, h * 0.12f, cx + w * 0.18f, h * 0.55f), paint)
        canvas.drawArc(RectF(cx - w * 0.12f, h * 0.18f, cx - w * 0.02f, h * 0.35f), 200f, 90f, false, paint)
        val knot = Path().apply {
            moveTo(cx, h * 0.55f)
            lineTo(cx - w * 0.04f, h * 0.6f)
            lineTo(cx + w * 0.04f, h * 0.6f)
            close()
        }
        canvas.drawPath(knot, paint)
        val string = Path().apply {
            moveTo(cx, h * 0.6f)
            cubicTo(cx + w * 0.06f, h * 0.7f, cx - w * 0.06f, h * 0.8f, cx, h * 0.9f)
        }
        canvas.drawPath(string, paint)
    }

    private fun drawHouse(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val body = RectF(w * 0.22f, h * 0.42f, w * 0.78f, h * 0.82f)
        canvas.drawRoundRect(body, 8f, 8f, paint)
        val roof = Path().apply {
            moveTo(w * 0.16f, h * 0.44f)
            lineTo(w * 0.5f, h * 0.16f)
            lineTo(w * 0.84f, h * 0.44f)
            close()
        }
        canvas.drawPath(roof, paint)
        // chimney
        canvas.drawRect(w * 0.62f, h * 0.2f, w * 0.72f, h * 0.38f, paint)
        canvas.drawRoundRect(RectF(w * 0.44f, h * 0.55f, w * 0.56f, h * 0.82f), 6f, 6f, paint)
        canvas.drawCircle(w * 0.52f, h * 0.68f, 5f, paint)
        canvas.drawRoundRect(RectF(w * 0.28f, h * 0.5f, w * 0.4f, h * 0.62f), 4f, 4f, paint)
        canvas.drawLine(w * 0.34f, h * 0.5f, w * 0.34f, h * 0.62f, paint)
        canvas.drawLine(w * 0.28f, h * 0.56f, w * 0.4f, h * 0.56f, paint)
        canvas.drawRoundRect(RectF(w * 0.6f, h * 0.5f, w * 0.72f, h * 0.62f), 4f, 4f, paint)
        canvas.drawLine(w * 0.66f, h * 0.5f, w * 0.66f, h * 0.62f, paint)
        canvas.drawLine(w * 0.6f, h * 0.56f, w * 0.72f, h * 0.56f, paint)
        canvas.drawLine(w * 0.1f, h * 0.82f, w * 0.9f, h * 0.82f, paint)
        // bushes
        canvas.drawCircle(w * 0.16f, h * 0.78f, w * 0.05f, paint)
        canvas.drawCircle(w * 0.84f, h * 0.78f, w * 0.05f, paint)
    }

    private fun drawCircleGuide(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        paint.pathEffect = DashPathEffect(floatArrayOf(24f, 18f), 0f)
        canvas.drawCircle(w / 2f, h / 2f, min(w, h) * 0.32f, paint)
        paint.pathEffect = null
    }

    private fun drawCat(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        // body
        canvas.drawOval(RectF(cx - w * 0.2f, h * 0.48f, cx + w * 0.2f, h * 0.82f), paint)
        // head
        canvas.drawCircle(cx, h * 0.36f, w * 0.16f, paint)
        // ears
        val leftEar = Path().apply {
            moveTo(cx - w * 0.12f, h * 0.28f)
            lineTo(cx - w * 0.18f, h * 0.12f)
            lineTo(cx - w * 0.02f, h * 0.24f)
            close()
        }
        val rightEar = Path().apply {
            moveTo(cx + w * 0.12f, h * 0.28f)
            lineTo(cx + w * 0.18f, h * 0.12f)
            lineTo(cx + w * 0.02f, h * 0.24f)
            close()
        }
        canvas.drawPath(leftEar, paint)
        canvas.drawPath(rightEar, paint)
        canvas.drawCircle(cx - w * 0.06f, h * 0.34f, 6f, paint)
        canvas.drawCircle(cx + w * 0.06f, h * 0.34f, 6f, paint)
        canvas.drawOval(RectF(cx - w * 0.03f, h * 0.4f, cx + w * 0.03f, h * 0.45f), paint)
        canvas.drawArc(RectF(cx - w * 0.06f, h * 0.42f, cx + w * 0.06f, h * 0.5f), 20f, 140f, false, paint)
        // whiskers
        canvas.drawLine(cx - w * 0.04f, h * 0.42f, cx - w * 0.2f, h * 0.38f, paint)
        canvas.drawLine(cx - w * 0.04f, h * 0.44f, cx - w * 0.2f, h * 0.44f, paint)
        canvas.drawLine(cx + w * 0.04f, h * 0.42f, cx + w * 0.2f, h * 0.38f, paint)
        canvas.drawLine(cx + w * 0.04f, h * 0.44f, cx + w * 0.2f, h * 0.44f, paint)
        // legs + tail
        canvas.drawRoundRect(RectF(cx - w * 0.14f, h * 0.75f, cx - w * 0.06f, h * 0.9f), 10f, 10f, paint)
        canvas.drawRoundRect(RectF(cx + w * 0.06f, h * 0.75f, cx + w * 0.14f, h * 0.9f), 10f, 10f, paint)
        canvas.drawArc(RectF(cx + w * 0.12f, h * 0.55f, cx + w * 0.32f, h * 0.85f), -20f, 160f, false, paint)
    }

    private fun drawFish(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        val step = stepOf(key)
        val body = Path().apply {
            moveTo(w * 0.28f, h * 0.5f)
            cubicTo(w * 0.38f, h * 0.32f, w * 0.68f, h * 0.32f, w * 0.75f, h * 0.5f)
            cubicTo(w * 0.68f, h * 0.68f, w * 0.38f, h * 0.68f, w * 0.28f, h * 0.5f)
        }
        if (include(step, 1)) canvas.drawPath(body, paint)
        if (include(step, 2)) {
            val tail = Path().apply {
                moveTo(w * 0.3f, h * 0.5f)
                lineTo(w * 0.12f, h * 0.34f)
                quadTo(w * 0.2f, h * 0.5f, w * 0.12f, h * 0.66f)
                close()
            }
            canvas.drawPath(tail, paint)
        }
        if (include(step, 3)) {
            canvas.drawCircle(w * 0.62f, h * 0.46f, 9f, paint)
            canvas.drawOval(RectF(w * 0.48f, h * 0.34f, w * 0.58f, h * 0.44f), paint)
            canvas.drawOval(RectF(w * 0.48f, h * 0.56f, w * 0.58f, h * 0.66f), paint)
            canvas.drawCircle(w * 0.82f, h * 0.38f, 12f, paint)
            canvas.drawCircle(w * 0.88f, h * 0.48f, 8f, paint)
            canvas.drawArc(RectF(w * 0.55f, h * 0.5f, w * 0.68f, h * 0.58f), 20f, 120f, false, paint)
        }
    }

    private fun drawTree(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        val step = stepOf(key)
        if (include(step, 1)) {
            canvas.drawRoundRect(RectF(w * 0.44f, h * 0.52f, w * 0.56f, h * 0.85f), 12f, 12f, paint)
        }
        if (include(step, 2)) {
            canvas.drawCircle(w * 0.5f, h * 0.35f, w * 0.2f, paint)
            canvas.drawCircle(w * 0.36f, h * 0.44f, w * 0.13f, paint)
            canvas.drawCircle(w * 0.64f, h * 0.44f, w * 0.13f, paint)
            canvas.drawCircle(w * 0.5f, h * 0.48f, w * 0.12f, paint)
        }
        if (include(step, 3)) {
            canvas.drawLine(w * 0.12f, h * 0.85f, w * 0.88f, h * 0.85f, paint)
            canvas.drawCircle(w * 0.22f, h * 0.8f, 10f, paint)
            canvas.drawCircle(w * 0.78f, h * 0.78f, 10f, paint)
            canvas.drawCircle(w * 0.42f, h * 0.3f, 6f, paint)
            canvas.drawCircle(w * 0.58f, h * 0.28f, 6f, paint)
        }
    }

    private fun drawFlower(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        val cy = h * 0.4f
        val r = w * 0.1f
        for (i in 0 until 8) {
            val angle = Math.toRadians((i * 45 - 90).toDouble())
            val px = cx + (cos(angle) * r * 1.55).toFloat()
            val py = cy + (sin(angle) * r * 1.55).toFloat()
            canvas.drawOval(
                RectF(px - r * 0.7f, py - r * 0.95f, px + r * 0.7f, py + r * 0.95f),
                paint
            )
        }
        canvas.drawCircle(cx, cy, r * 0.85f, paint)
        // stem with curve
        val stem = Path().apply {
            moveTo(cx, cy + r)
            cubicTo(cx + w * 0.04f, h * 0.6f, cx - w * 0.04f, h * 0.72f, cx, h * 0.85f)
        }
        canvas.drawPath(stem, paint)
        val leafL = Path().apply {
            moveTo(cx, h * 0.68f)
            quadTo(cx - w * 0.16f, h * 0.62f, cx - w * 0.02f, h * 0.74f)
        }
        val leafR = Path().apply {
            moveTo(cx, h * 0.72f)
            quadTo(cx + w * 0.16f, h * 0.66f, cx + w * 0.02f, h * 0.78f)
        }
        canvas.drawPath(leafL, paint)
        canvas.drawPath(leafR, paint)
    }

    private fun drawSun(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        val step = stepOf(key)
        val cx = w / 2f
        val cy = h / 2f
        val r = min(w, h) * 0.22f
        if (include(step, 1)) canvas.drawCircle(cx, cy, r, paint)
        if (include(step, 2)) {
            for (i in 0 until 8) {
                val angle = Math.toRadians((i * 45).toDouble())
                val x1 = cx + (cos(angle) * r * 1.2).toFloat()
                val y1 = cy + (sin(angle) * r * 1.2).toFloat()
                val x2 = cx + (cos(angle) * r * 1.55).toFloat()
                val y2 = cy + (sin(angle) * r * 1.55).toFloat()
                canvas.drawLine(x1, y1, x2, y2, paint)
            }
        }
        if (include(step, 3)) {
            canvas.drawCircle(cx - r * 0.35f, cy - r * 0.1f, 8f, paint)
            canvas.drawCircle(cx + r * 0.35f, cy - r * 0.1f, 8f, paint)
            canvas.drawArc(
                RectF(cx - r * 0.45f, cy - r * 0.05f, cx + r * 0.45f, cy + r * 0.55f),
                20f, 140f, false, paint
            )
        }
    }

    private fun drawCar(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        val step = stepOf(key)
        if (include(step, 1)) {
            val body = Path().apply {
                moveTo(w * 0.12f, h * 0.58f)
                lineTo(w * 0.22f, h * 0.58f)
                lineTo(w * 0.3f, h * 0.42f)
                lineTo(w * 0.62f, h * 0.42f)
                lineTo(w * 0.74f, h * 0.58f)
                lineTo(w * 0.88f, h * 0.58f)
                lineTo(w * 0.88f, h * 0.7f)
                lineTo(w * 0.12f, h * 0.7f)
                close()
            }
            canvas.drawPath(body, paint)
        }
        if (include(step, 2)) {
            canvas.drawCircle(w * 0.3f, h * 0.72f, w * 0.07f, paint)
            canvas.drawCircle(w * 0.7f, h * 0.72f, w * 0.07f, paint)
            canvas.drawCircle(w * 0.3f, h * 0.72f, w * 0.03f, paint)
            canvas.drawCircle(w * 0.7f, h * 0.72f, w * 0.03f, paint)
        }
        if (include(step, 3)) {
            canvas.drawRect(w * 0.34f, h * 0.46f, w * 0.46f, h * 0.56f, paint)
            canvas.drawRect(w * 0.5f, h * 0.46f, w * 0.62f, h * 0.56f, paint)
            canvas.drawLine(w * 0.48f, h * 0.42f, w * 0.48f, h * 0.58f, paint)
            canvas.drawCircle(w * 0.82f, h * 0.62f, 6f, paint)
        }
    }

    private fun drawCastle(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        canvas.drawRect(w * 0.22f, h * 0.42f, w * 0.78f, h * 0.82f, paint)
        canvas.drawRect(w * 0.14f, h * 0.28f, w * 0.28f, h * 0.82f, paint)
        canvas.drawRect(w * 0.72f, h * 0.28f, w * 0.86f, h * 0.82f, paint)
        // battlements
        for (i in 0..4) {
            val x = w * (0.24f + i * 0.11f)
            canvas.drawRect(x, h * 0.34f, x + w * 0.05f, h * 0.42f, paint)
        }
        canvas.drawRect(w * 0.14f, h * 0.2f, w * 0.28f, h * 0.28f, paint)
        canvas.drawRect(w * 0.72f, h * 0.2f, w * 0.86f, h * 0.28f, paint)
        canvas.drawRect(w * 0.44f, h * 0.58f, w * 0.56f, h * 0.82f, paint)
        canvas.drawCircle(w * 0.5f, h * 0.68f, 6f, paint)
        canvas.drawRect(w * 0.32f, h * 0.5f, w * 0.4f, h * 0.6f, paint)
        canvas.drawRect(w * 0.6f, h * 0.5f, w * 0.68f, h * 0.6f, paint)
        canvas.drawLine(w * 0.08f, h * 0.82f, w * 0.92f, h * 0.82f, paint)
        // flag
        canvas.drawLine(w * 0.5f, h * 0.18f, w * 0.5f, h * 0.34f, paint)
        val flag = Path().apply {
            moveTo(w * 0.5f, h * 0.18f)
            lineTo(w * 0.62f, h * 0.22f)
            lineTo(w * 0.5f, h * 0.26f)
        }
        canvas.drawPath(flag, paint)
    }

    private fun drawRobot(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        canvas.drawRect(w * 0.35f, h * 0.18f, w * 0.65f, h * 0.4f, paint)
        canvas.drawRect(w * 0.3f, h * 0.42f, w * 0.7f, h * 0.72f, paint)
        canvas.drawCircle(w * 0.42f, h * 0.28f, 12f, paint)
        canvas.drawCircle(w * 0.58f, h * 0.28f, 12f, paint)
        canvas.drawRect(w * 0.42f, h * 0.34f, w * 0.58f, h * 0.37f, paint)
        canvas.drawLine(w * 0.5f, h * 0.12f, w * 0.5f, h * 0.18f, paint)
        canvas.drawCircle(w * 0.5f, h * 0.1f, 8f, paint)
        canvas.drawLine(w * 0.3f, h * 0.5f, w * 0.18f, h * 0.62f, paint)
        canvas.drawLine(w * 0.7f, h * 0.5f, w * 0.82f, h * 0.62f, paint)
        canvas.drawRect(w * 0.36f, h * 0.72f, w * 0.46f, h * 0.88f, paint)
        canvas.drawRect(w * 0.54f, h * 0.72f, w * 0.64f, h * 0.88f, paint)
        canvas.drawRect(w * 0.4f, h * 0.5f, w * 0.6f, h * 0.58f, paint)
    }

    private fun drawStarGuide(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        paint.pathEffect = DashPathEffect(floatArrayOf(20f, 14f), 0f)
        val path = starPath(w / 2f, h / 2f, min(w, h) * 0.34f, min(w, h) * 0.14f)
        canvas.drawPath(path, paint)
        paint.pathEffect = null
    }

    private fun starPath(cx: Float, cy: Float, outer: Float, inner: Float): Path {
        val path = Path()
        for (i in 0 until 10) {
            val angle = Math.toRadians((-90 + i * 36).toDouble())
            val r = if (i % 2 == 0) outer else inner
            val x = cx + (cos(angle) * r).toFloat()
            val y = cy + (sin(angle) * r).toFloat()
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        path.close()
        return path
    }

    private fun drawBird(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w * 0.48f
        canvas.drawOval(RectF(cx - w * 0.16f, h * 0.42f, cx + w * 0.18f, h * 0.7f), paint)
        canvas.drawCircle(cx + w * 0.12f, h * 0.36f, w * 0.1f, paint)
        canvas.drawCircle(cx + w * 0.14f, h * 0.34f, 5f, paint)
        val beak = Path().apply {
            moveTo(cx + w * 0.2f, h * 0.36f)
            lineTo(cx + w * 0.3f, h * 0.38f)
            lineTo(cx + w * 0.2f, h * 0.42f)
            close()
        }
        canvas.drawPath(beak, paint)
        val wing = Path().apply {
            moveTo(cx - w * 0.02f, h * 0.5f)
            cubicTo(cx - w * 0.2f, h * 0.35f, cx - w * 0.28f, h * 0.55f, cx - w * 0.08f, h * 0.6f)
        }
        canvas.drawPath(wing, paint)
        canvas.drawLine(cx - w * 0.04f, h * 0.7f, cx - w * 0.08f, h * 0.85f, paint)
        canvas.drawLine(cx + w * 0.06f, h * 0.7f, cx + w * 0.1f, h * 0.85f, paint)
        canvas.drawLine(cx - w * 0.12f, h * 0.85f, cx - w * 0.02f, h * 0.85f, paint)
        canvas.drawLine(cx + w * 0.04f, h * 0.85f, cx + w * 0.14f, h * 0.85f, paint)
        // crest
        canvas.drawArc(RectF(cx + w * 0.05f, h * 0.22f, cx + w * 0.2f, h * 0.36f), 200f, 100f, false, paint)
    }

    private fun drawWaveGuide(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        paint.pathEffect = DashPathEffect(floatArrayOf(18f, 12f), 0f)
        for (row in 0..2) {
            val path = Path()
            val y = h * (0.32f + row * 0.18f)
            path.moveTo(w * 0.08f, y)
            var x = w * 0.08f
            var up = true
            while (x < w * 0.92f) {
                val nx = x + w * 0.12f
                val cy = if (up) y - h * 0.06f else y + h * 0.06f
                path.quadTo((x + nx) / 2f, cy, nx, y)
                x = nx
                up = !up
            }
            canvas.drawPath(path, paint)
        }
        paint.pathEffect = null
    }

    private fun drawBoat(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        val step = stepOf(key)
        if (include(step, 1)) {
            val hull = Path().apply {
                moveTo(w * 0.18f, h * 0.62f)
                lineTo(w * 0.82f, h * 0.62f)
                lineTo(w * 0.72f, h * 0.78f)
                lineTo(w * 0.28f, h * 0.78f)
                close()
            }
            canvas.drawPath(hull, paint)
        }
        if (include(step, 2)) {
            canvas.drawLine(w * 0.5f, h * 0.62f, w * 0.5f, h * 0.22f, paint)
        }
        if (include(step, 3)) {
            val sail = Path().apply {
                moveTo(w * 0.5f, h * 0.24f)
                lineTo(w * 0.72f, h * 0.58f)
                lineTo(w * 0.5f, h * 0.58f)
                close()
            }
            canvas.drawPath(sail, paint)
            val sail2 = Path().apply {
                moveTo(w * 0.5f, h * 0.32f)
                lineTo(w * 0.34f, h * 0.58f)
                lineTo(w * 0.5f, h * 0.58f)
                close()
            }
            canvas.drawPath(sail2, paint)
        }
        if (include(step, 4)) {
            val wave = Path()
            wave.moveTo(w * 0.1f, h * 0.84f)
            wave.quadTo(w * 0.25f, h * 0.78f, w * 0.4f, h * 0.84f)
            wave.quadTo(w * 0.55f, h * 0.9f, w * 0.7f, h * 0.84f)
            wave.quadTo(w * 0.85f, h * 0.78f, w * 0.95f, h * 0.84f)
            canvas.drawPath(wave, paint)
            canvas.drawLine(w * 0.5f, h * 0.22f, w * 0.58f, h * 0.28f, paint)
        }
    }

    private fun drawButterfly(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        val step = stepOf(key)
        val cx = w / 2f
        val cy = h * 0.48f
        if (include(step, 1)) {
            canvas.drawLine(cx, h * 0.28f, cx, h * 0.72f, paint)
            canvas.drawCircle(cx, cy, 10f, paint)
        }
        if (include(step, 2)) {
            canvas.drawOval(RectF(cx - w * 0.32f, cy - h * 0.22f, cx - w * 0.02f, cy), paint)
            canvas.drawOval(RectF(cx + w * 0.02f, cy - h * 0.22f, cx + w * 0.32f, cy), paint)
            canvas.drawOval(RectF(cx - w * 0.28f, cy, cx - w * 0.02f, cy + h * 0.2f), paint)
            canvas.drawOval(RectF(cx + w * 0.02f, cy, cx + w * 0.28f, cy + h * 0.2f), paint)
        }
        if (include(step, 3)) {
            canvas.drawCircle(cx - w * 0.18f, cy - h * 0.1f, 12f, paint)
            canvas.drawCircle(cx + w * 0.18f, cy - h * 0.1f, 12f, paint)
            canvas.drawLine(cx, h * 0.28f, cx - w * 0.06f, h * 0.18f, paint)
            canvas.drawLine(cx, h * 0.28f, cx + w * 0.06f, h * 0.18f, paint)
        }
    }

    private fun drawCity(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val heights = floatArrayOf(0.55f, 0.35f, 0.48f, 0.28f, 0.42f, 0.38f, 0.52f)
        var x = w * 0.08f
        val base = h * 0.82f
        heights.forEachIndexed { index, topRatio ->
            val bw = w * 0.11f
            val top = h * topRatio
            canvas.drawRect(x, top, x + bw, base, paint)
            val rows = ((base - top) / (h * 0.06f)).toInt().coerceAtLeast(2)
            for (r in 0 until rows) {
                for (c in 0..1) {
                    val wx = x + bw * (0.2f + c * 0.35f)
                    val wy = top + h * 0.04f + r * h * 0.06f
                    if (wy + h * 0.03f < base - 8) {
                        canvas.drawRect(wx, wy, wx + bw * 0.18f, wy + h * 0.03f, paint)
                    }
                }
            }
            if (index % 2 == 0) {
                canvas.drawLine(x + bw / 2, top, x + bw / 2, top - h * 0.04f, paint)
            }
            x += bw + w * 0.015f
        }
        canvas.drawLine(w * 0.05f, base, w * 0.95f, base, paint)
        canvas.drawCircle(w * 0.82f, h * 0.18f, w * 0.05f, paint)
    }

    private fun drawDragon(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        val step = stepOf(key)
        if (include(step, 1)) {
            // body S-curve
            val body = Path()
            body.moveTo(w * 0.2f, h * 0.55f)
            body.cubicTo(w * 0.35f, h * 0.35f, w * 0.5f, h * 0.75f, w * 0.68f, h * 0.48f)
            canvas.drawPath(body, paint)
        }
        if (include(step, 2)) {
            canvas.drawCircle(w * 0.74f, h * 0.42f, w * 0.07f, paint)
            val snout = Path().apply {
                moveTo(w * 0.8f, h * 0.42f)
                lineTo(w * 0.92f, h * 0.4f)
                lineTo(w * 0.8f, h * 0.48f)
            }
            canvas.drawPath(snout, paint)
        }
        if (include(step, 3)) {
            // legs / claws
            canvas.drawLine(w * 0.32f, h * 0.52f, w * 0.28f, h * 0.68f, paint)
            canvas.drawLine(w * 0.48f, h * 0.62f, w * 0.46f, h * 0.78f, paint)
            canvas.drawLine(w * 0.6f, h * 0.55f, w * 0.64f, h * 0.7f, paint)
            // horns
            canvas.drawLine(w * 0.7f, h * 0.36f, w * 0.66f, h * 0.26f, paint)
            canvas.drawLine(w * 0.76f, h * 0.36f, w * 0.78f, h * 0.24f, paint)
        }
        if (include(step, 4)) {
            val wing = Path().apply {
                moveTo(w * 0.42f, h * 0.48f)
                quadTo(w * 0.3f, h * 0.2f, w * 0.18f, h * 0.4f)
                quadTo(w * 0.28f, h * 0.45f, w * 0.4f, h * 0.5f)
            }
            canvas.drawPath(wing, paint)
            canvas.drawCircle(w * 0.76f, h * 0.4f, 5f, paint)
        }
        if (include(step, 5)) {
            val tail = Path().apply {
                moveTo(w * 0.2f, h * 0.55f)
                quadTo(w * 0.1f, h * 0.62f, w * 0.12f, h * 0.72f)
                lineTo(w * 0.06f, h * 0.7f)
                lineTo(w * 0.14f, h * 0.78f)
            }
            canvas.drawPath(tail, paint)
            canvas.drawCircle(w * 0.88f, h * 0.36f, 8f, paint)
            canvas.drawCircle(w * 0.92f, h * 0.32f, 5f, paint)
        }
    }

    private fun drawFace(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        val step = stepOf(key)
        val cx = w / 2f
        val cy = h * 0.48f
        val r = min(w, h) * 0.32f
        if (include(step, 1)) {
            canvas.drawOval(RectF(cx - r * 0.85f, cy - r, cx + r * 0.85f, cy + r * 1.05f), paint)
        }
        if (include(step, 2)) {
            // eye line guides
            canvas.drawLine(cx - r * 0.7f, cy - r * 0.15f, cx + r * 0.7f, cy - r * 0.15f, paint)
            canvas.drawOval(
                RectF(cx - r * 0.45f, cy - r * 0.28f, cx - r * 0.15f, cy - r * 0.02f),
                paint
            )
            canvas.drawOval(
                RectF(cx + r * 0.15f, cy - r * 0.28f, cx + r * 0.45f, cy - r * 0.02f),
                paint
            )
        }
        if (include(step, 3)) {
            val nose = Path().apply {
                moveTo(cx, cy - r * 0.05f)
                lineTo(cx - r * 0.08f, cy + r * 0.2f)
                lineTo(cx + r * 0.08f, cy + r * 0.2f)
            }
            canvas.drawPath(nose, paint)
            canvas.drawArc(
                RectF(cx - r * 0.35f, cy + r * 0.25f, cx + r * 0.35f, cy + r * 0.55f),
                20f, 140f, false, paint
            )
        }
        if (include(step, 4)) {
            // hair / ears / brows
            canvas.drawArc(
                RectF(cx - r * 0.9f, cy - r * 1.15f, cx + r * 0.9f, cy - r * 0.2f),
                200f, 140f, false, paint
            )
            canvas.drawOval(
                RectF(cx - r * 1.05f, cy - r * 0.15f, cx - r * 0.78f, cy + r * 0.25f),
                paint
            )
            canvas.drawOval(
                RectF(cx + r * 0.78f, cy - r * 0.15f, cx + r * 1.05f, cy + r * 0.25f),
                paint
            )
            canvas.drawLine(cx - r * 0.5f, cy - r * 0.35f, cx - r * 0.15f, cy - r * 0.32f, paint)
            canvas.drawLine(cx + r * 0.15f, cy - r * 0.32f, cx + r * 0.5f, cy - r * 0.35f, paint)
        }
    }

    private fun drawLandscape(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        val step = stepOf(key)
        if (include(step, 1)) {
            // far mountains
            val m1 = Path().apply {
                moveTo(0f, h * 0.55f)
                lineTo(w * 0.25f, h * 0.28f)
                lineTo(w * 0.45f, h * 0.5f)
                lineTo(w * 0.65f, h * 0.22f)
                lineTo(w * 0.9f, h * 0.48f)
                lineTo(w.toFloat(), h * 0.4f)
                lineTo(w.toFloat(), h * 0.7f)
                lineTo(0f, h * 0.7f)
                close()
            }
            canvas.drawPath(m1, paint)
        }
        if (include(step, 2)) {
            val hill = Path().apply {
                moveTo(0f, h * 0.7f)
                quadTo(w * 0.3f, h * 0.55f, w * 0.55f, h * 0.68f)
                quadTo(w * 0.75f, h * 0.8f, w.toFloat(), h * 0.65f)
                lineTo(w.toFloat(), h * 0.88f)
                lineTo(0f, h * 0.88f)
                close()
            }
            canvas.drawPath(hill, paint)
        }
        if (include(step, 3)) {
            canvas.drawCircle(w * 0.78f, h * 0.18f, w * 0.06f, paint)
            canvas.drawLine(w * 0.08f, h * 0.88f, w * 0.92f, h * 0.88f, paint)
        }
        if (include(step, 4)) {
            // tree accents
            canvas.drawLine(w * 0.22f, h * 0.88f, w * 0.22f, h * 0.7f, paint)
            canvas.drawCircle(w * 0.22f, h * 0.66f, w * 0.05f, paint)
            canvas.drawLine(w * 0.4f, h * 0.88f, w * 0.4f, h * 0.74f, paint)
            canvas.drawCircle(w * 0.4f, h * 0.7f, w * 0.04f, paint)
            canvas.drawRect(w * 0.58f, h * 0.72f, w * 0.7f, h * 0.88f, paint)
            canvas.drawLine(w * 0.56f, h * 0.72f, w * 0.64f, h * 0.6f, paint)
            canvas.drawLine(w * 0.64f, h * 0.6f, w * 0.72f, h * 0.72f, paint)
        }
    }

    private fun drawOwl(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        val step = stepOf(key)
        val cx = w / 2f
        if (include(step, 1)) {
            canvas.drawOval(RectF(w * 0.3f, h * 0.28f, w * 0.7f, h * 0.82f), paint)
        }
        if (include(step, 2)) {
            canvas.drawCircle(cx - w * 0.1f, h * 0.42f, w * 0.09f, paint)
            canvas.drawCircle(cx + w * 0.1f, h * 0.42f, w * 0.09f, paint)
            canvas.drawCircle(cx - w * 0.1f, h * 0.42f, w * 0.035f, paint)
            canvas.drawCircle(cx + w * 0.1f, h * 0.42f, w * 0.035f, paint)
        }
        if (include(step, 3)) {
            val beak = Path().apply {
                moveTo(cx, h * 0.48f)
                lineTo(cx - w * 0.04f, h * 0.56f)
                lineTo(cx + w * 0.04f, h * 0.56f)
                close()
            }
            canvas.drawPath(beak, paint)
            // ear tufts
            canvas.drawLine(w * 0.34f, h * 0.32f, w * 0.28f, h * 0.18f, paint)
            canvas.drawLine(w * 0.66f, h * 0.32f, w * 0.72f, h * 0.18f, paint)
            canvas.drawLine(w * 0.34f, h * 0.32f, w * 0.36f, h * 0.22f, paint)
            canvas.drawLine(w * 0.66f, h * 0.32f, w * 0.64f, h * 0.22f, paint)
        }
        if (include(step, 4)) {
            // wing curves + feet
            canvas.drawArc(RectF(w * 0.28f, h * 0.5f, w * 0.48f, h * 0.78f), 40f, 160f, false, paint)
            canvas.drawArc(RectF(w * 0.52f, h * 0.5f, w * 0.72f, h * 0.78f), -20f, 160f, false, paint)
            canvas.drawLine(cx - w * 0.06f, h * 0.82f, cx - w * 0.1f, h * 0.9f, paint)
            canvas.drawLine(cx + w * 0.06f, h * 0.82f, cx + w * 0.1f, h * 0.9f, paint)
            canvas.drawLine(cx - w * 0.1f, h * 0.9f, cx - w * 0.14f, h * 0.88f, paint)
            canvas.drawLine(cx + w * 0.1f, h * 0.9f, cx + w * 0.14f, h * 0.88f, paint)
        }
    }
}
