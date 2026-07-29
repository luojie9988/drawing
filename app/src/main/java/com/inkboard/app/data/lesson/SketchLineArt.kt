package com.inkboard.app.data.lesson

import android.graphics.Canvas
import android.graphics.DashPathEffect
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import kotlin.math.cos
import kotlin.math.sin

/**
 * 儿童简笔画风格线稿：圆润轮廓、可爱五官、适合临摹。
 */
object SketchLineArt {

    fun tryDraw(key: String, canvas: Canvas, w: Int, h: Int, paint: Paint, dashed: Boolean): Boolean {
        if (!key.startsWith("sketch_")) return false
        val stroke = Paint(paint).apply {
            strokeWidth = (w / 110f).coerceIn(3.5f, 10f)
            if (dashed) {
                pathEffect = DashPathEffect(floatArrayOf(w * 0.018f, w * 0.014f), 0f)
            }
        }
        when {
            key.contains("chick") -> drawChick(canvas, w, h, stroke)
            key.contains("duck") -> drawDuck(canvas, w, h, stroke)
            key.contains("puppy") -> drawPuppy(canvas, w, h, stroke)
            key.contains("bunny") -> drawBunny(canvas, w, h, stroke)
            key.contains("piggy") -> drawPiggy(canvas, w, h, stroke)
            key.contains("panda") -> drawPanda(canvas, w, h, stroke)
            key.contains("penguin") -> drawPenguin(canvas, w, h, stroke)
            key.contains("apple") -> drawApple(canvas, w, h, stroke)
            key.contains("strawberry") -> drawStrawberry(canvas, w, h, stroke)
            key.contains("icecream") -> drawIceCream(canvas, w, h, stroke)
            key.contains("mushroom") -> drawMushroom(canvas, w, h, stroke)
            key.contains("plane") -> drawPlane(canvas, w, h, stroke)
            key.contains("snail") -> drawSnail(canvas, w, h, stroke)
            key.contains("whale") -> drawWhale(canvas, w, h, stroke)
            key.contains("fox") -> drawFox(canvas, w, h, stroke)
            key.contains("cupcake") -> drawCupcake(canvas, w, h, stroke)
            key.contains("teddy") -> drawTeddy(canvas, w, h, stroke)
            key.contains("goldfish") -> drawGoldfish(canvas, w, h, stroke)
            key.contains("cactus") -> drawCactus(canvas, w, h, stroke)
            key.contains("rainbow") -> drawRainbow(canvas, w, h, stroke)
            else -> drawChick(canvas, w, h, stroke)
        }
        return true
    }

    private fun eyes(canvas: Canvas, paint: Paint, lx: Float, ly: Float, rx: Float, ry: Float, r: Float) {
        canvas.drawCircle(lx, ly, r, paint)
        canvas.drawCircle(rx, ry, r, paint)
    }

    private fun smile(canvas: Canvas, paint: Paint, cx: Float, cy: Float, rw: Float, rh: Float) {
        canvas.drawArc(RectF(cx - rw, cy - rh, cx + rw, cy + rh), 20f, 140f, false, paint)
    }

    private fun drawChick(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        // body
        canvas.drawOval(RectF(cx - w * 0.18f, h * 0.42f, cx + w * 0.18f, h * 0.78f), paint)
        // head
        canvas.drawCircle(cx, h * 0.36f, w * 0.14f, paint)
        // tuft
        val tuft = Path().apply {
            moveTo(cx - w * 0.04f, h * 0.24f)
            quadTo(cx - w * 0.02f, h * 0.14f, cx, h * 0.22f)
            quadTo(cx + w * 0.02f, h * 0.14f, cx + w * 0.04f, h * 0.24f)
        }
        canvas.drawPath(tuft, paint)
        eyes(canvas, paint, cx - w * 0.05f, h * 0.34f, cx + w * 0.05f, h * 0.34f, 5f)
        // beak
        val beak = Path().apply {
            moveTo(cx - w * 0.03f, h * 0.4f)
            lineTo(cx, h * 0.44f)
            lineTo(cx + w * 0.03f, h * 0.4f)
        }
        canvas.drawPath(beak, paint)
        // wing
        canvas.drawArc(RectF(cx - w * 0.02f, h * 0.5f, cx + w * 0.16f, h * 0.68f), -20f, 160f, false, paint)
        // feet
        canvas.drawLine(cx - w * 0.06f, h * 0.78f, cx - w * 0.1f, h * 0.88f, paint)
        canvas.drawLine(cx - w * 0.1f, h * 0.88f, cx - w * 0.14f, h * 0.86f, paint)
        canvas.drawLine(cx - w * 0.1f, h * 0.88f, cx - w * 0.08f, h * 0.9f, paint)
        canvas.drawLine(cx + w * 0.06f, h * 0.78f, cx + w * 0.1f, h * 0.88f, paint)
        canvas.drawLine(cx + w * 0.1f, h * 0.88f, cx + w * 0.14f, h * 0.86f, paint)
        canvas.drawLine(cx + w * 0.1f, h * 0.88f, cx + w * 0.08f, h * 0.9f, paint)
    }

    private fun drawDuck(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawOval(RectF(cx - w * 0.2f, h * 0.48f, cx + w * 0.22f, h * 0.78f), paint)
        canvas.drawCircle(cx + w * 0.08f, h * 0.38f, w * 0.13f, paint)
        // beak
        val beak = Path().apply {
            moveTo(cx + w * 0.18f, h * 0.38f)
            quadTo(cx + w * 0.34f, h * 0.4f, cx + w * 0.2f, h * 0.46f)
            close()
        }
        canvas.drawPath(beak, paint)
        canvas.drawCircle(cx + w * 0.1f, h * 0.35f, 6f, paint)
        // wing
        canvas.drawOval(RectF(cx - w * 0.08f, h * 0.52f, cx + w * 0.14f, h * 0.68f), paint)
        // tail fluff
        canvas.drawArc(RectF(cx - w * 0.28f, h * 0.5f, cx - w * 0.12f, h * 0.66f), 200f, 120f, false, paint)
        // feet
        canvas.drawLine(cx - w * 0.04f, h * 0.78f, cx - w * 0.08f, h * 0.9f, paint)
        canvas.drawLine(cx + w * 0.08f, h * 0.78f, cx + w * 0.12f, h * 0.9f, paint)
        canvas.drawLine(cx - w * 0.12f, h * 0.9f, cx - w * 0.02f, h * 0.9f, paint)
        canvas.drawLine(cx + w * 0.06f, h * 0.9f, cx + w * 0.16f, h * 0.9f, paint)
    }

    private fun drawPuppy(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawCircle(cx, h * 0.36f, w * 0.16f, paint)
        // floppy ears
        canvas.drawOval(RectF(cx - w * 0.28f, h * 0.28f, cx - w * 0.12f, h * 0.52f), paint)
        canvas.drawOval(RectF(cx + w * 0.12f, h * 0.28f, cx + w * 0.28f, h * 0.52f), paint)
        eyes(canvas, paint, cx - w * 0.06f, h * 0.34f, cx + w * 0.06f, h * 0.34f, 6f)
        // nose + muzzle
        canvas.drawOval(RectF(cx - w * 0.07f, h * 0.4f, cx + w * 0.07f, h * 0.5f), paint)
        canvas.drawOval(RectF(cx - w * 0.03f, h * 0.42f, cx + w * 0.03f, h * 0.47f), paint)
        smile(canvas, paint, cx, h * 0.46f, w * 0.04f, w * 0.03f)
        // body
        canvas.drawOval(RectF(cx - w * 0.18f, h * 0.5f, cx + w * 0.18f, h * 0.78f), paint)
        // legs
        canvas.drawRoundRect(RectF(cx - w * 0.14f, h * 0.72f, cx - w * 0.06f, h * 0.9f), 12f, 12f, paint)
        canvas.drawRoundRect(RectF(cx + w * 0.06f, h * 0.72f, cx + w * 0.14f, h * 0.9f), 12f, 12f, paint)
        // tail
        canvas.drawArc(RectF(cx + w * 0.12f, h * 0.55f, cx + w * 0.3f, h * 0.75f), -30f, 140f, false, paint)
        // spots
        canvas.drawCircle(cx + w * 0.08f, h * 0.6f, 10f, paint)
        canvas.drawCircle(cx - w * 0.1f, h * 0.66f, 8f, paint)
    }

    private fun drawBunny(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawCircle(cx, h * 0.48f, w * 0.16f, paint)
        // long ears
        canvas.drawOval(RectF(cx - w * 0.16f, h * 0.12f, cx - w * 0.04f, h * 0.42f), paint)
        canvas.drawOval(RectF(cx + w * 0.04f, h * 0.12f, cx + w * 0.16f, h * 0.42f), paint)
        canvas.drawOval(RectF(cx - w * 0.13f, h * 0.18f, cx - w * 0.07f, h * 0.38f), paint)
        canvas.drawOval(RectF(cx + w * 0.07f, h * 0.18f, cx + w * 0.13f, h * 0.38f), paint)
        eyes(canvas, paint, cx - w * 0.06f, h * 0.46f, cx + w * 0.06f, h * 0.46f, 6f)
        canvas.drawOval(RectF(cx - w * 0.03f, h * 0.52f, cx + w * 0.03f, h * 0.56f), paint)
        smile(canvas, paint, cx, h * 0.55f, w * 0.05f, w * 0.03f)
        // whiskers
        canvas.drawLine(cx - w * 0.04f, h * 0.54f, cx - w * 0.16f, h * 0.5f, paint)
        canvas.drawLine(cx - w * 0.04f, h * 0.55f, cx - w * 0.16f, h * 0.56f, paint)
        canvas.drawLine(cx + w * 0.04f, h * 0.54f, cx + w * 0.16f, h * 0.5f, paint)
        canvas.drawLine(cx + w * 0.04f, h * 0.55f, cx + w * 0.16f, h * 0.56f, paint)
        // body + feet
        canvas.drawOval(RectF(cx - w * 0.14f, h * 0.62f, cx + w * 0.14f, h * 0.86f), paint)
        canvas.drawOval(RectF(cx - w * 0.16f, h * 0.82f, cx - w * 0.04f, h * 0.92f), paint)
        canvas.drawOval(RectF(cx + w * 0.04f, h * 0.82f, cx + w * 0.16f, h * 0.92f), paint)
        canvas.drawCircle(cx + w * 0.14f, h * 0.78f, 12f, paint) // puff tail
    }

    private fun drawPiggy(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawOval(RectF(cx - w * 0.2f, h * 0.32f, cx + w * 0.2f, h * 0.7f), paint)
        // ears
        val leftEar = Path().apply {
            moveTo(cx - w * 0.14f, h * 0.36f)
            lineTo(cx - w * 0.22f, h * 0.22f)
            lineTo(cx - w * 0.06f, h * 0.32f)
        }
        val rightEar = Path().apply {
            moveTo(cx + w * 0.14f, h * 0.36f)
            lineTo(cx + w * 0.22f, h * 0.22f)
            lineTo(cx + w * 0.06f, h * 0.32f)
        }
        canvas.drawPath(leftEar, paint)
        canvas.drawPath(rightEar, paint)
        eyes(canvas, paint, cx - w * 0.08f, h * 0.42f, cx + w * 0.08f, h * 0.42f, 6f)
        // snout
        canvas.drawOval(RectF(cx - w * 0.09f, h * 0.48f, cx + w * 0.09f, h * 0.6f), paint)
        canvas.drawCircle(cx - w * 0.03f, h * 0.54f, 4f, paint)
        canvas.drawCircle(cx + w * 0.03f, h * 0.54f, 4f, paint)
        // legs
        canvas.drawRoundRect(RectF(cx - w * 0.14f, h * 0.66f, cx - w * 0.06f, h * 0.86f), 10f, 10f, paint)
        canvas.drawRoundRect(RectF(cx + w * 0.06f, h * 0.66f, cx + w * 0.14f, h * 0.86f), 10f, 10f, paint)
        // curly tail
        canvas.drawArc(RectF(cx + w * 0.16f, h * 0.55f, cx + w * 0.28f, h * 0.68f), 40f, 260f, false, paint)
    }

    private fun drawPanda(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawCircle(cx, h * 0.38f, w * 0.16f, paint)
        canvas.drawCircle(cx - w * 0.14f, h * 0.24f, w * 0.07f, paint)
        canvas.drawCircle(cx + w * 0.14f, h * 0.24f, w * 0.07f, paint)
        // eye patches
        canvas.drawOval(RectF(cx - w * 0.12f, h * 0.32f, cx - w * 0.02f, h * 0.44f), paint)
        canvas.drawOval(RectF(cx + w * 0.02f, h * 0.32f, cx + w * 0.12f, h * 0.44f), paint)
        eyes(canvas, paint, cx - w * 0.07f, h * 0.38f, cx + w * 0.07f, h * 0.38f, 5f)
        canvas.drawOval(RectF(cx - w * 0.03f, h * 0.44f, cx + w * 0.03f, h * 0.49f), paint)
        smile(canvas, paint, cx, h * 0.48f, w * 0.05f, w * 0.03f)
        canvas.drawOval(RectF(cx - w * 0.18f, h * 0.52f, cx + w * 0.18f, h * 0.82f), paint)
        canvas.drawOval(RectF(cx - w * 0.26f, h * 0.55f, cx - w * 0.12f, h * 0.72f), paint)
        canvas.drawOval(RectF(cx + w * 0.12f, h * 0.55f, cx + w * 0.26f, h * 0.72f), paint)
        canvas.drawRoundRect(RectF(cx - w * 0.12f, h * 0.78f, cx - w * 0.04f, h * 0.92f), 10f, 10f, paint)
        canvas.drawRoundRect(RectF(cx + w * 0.04f, h * 0.78f, cx + w * 0.12f, h * 0.92f), 10f, 10f, paint)
    }

    private fun drawPenguin(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawOval(RectF(cx - w * 0.16f, h * 0.28f, cx + w * 0.16f, h * 0.82f), paint)
        canvas.drawOval(RectF(cx - w * 0.1f, h * 0.4f, cx + w * 0.1f, h * 0.72f), paint)
        canvas.drawCircle(cx, h * 0.28f, w * 0.12f, paint)
        eyes(canvas, paint, cx - w * 0.04f, h * 0.26f, cx + w * 0.04f, h * 0.26f, 5f)
        val beak = Path().apply {
            moveTo(cx - w * 0.03f, h * 0.3f)
            lineTo(cx, h * 0.36f)
            lineTo(cx + w * 0.03f, h * 0.3f)
        }
        canvas.drawPath(beak, paint)
        // flippers
        canvas.drawOval(RectF(cx - w * 0.28f, h * 0.45f, cx - w * 0.14f, h * 0.7f), paint)
        canvas.drawOval(RectF(cx + w * 0.14f, h * 0.45f, cx + w * 0.28f, h * 0.7f), paint)
        // feet
        canvas.drawOval(RectF(cx - w * 0.14f, h * 0.8f, cx - w * 0.02f, h * 0.9f), paint)
        canvas.drawOval(RectF(cx + w * 0.02f, h * 0.8f, cx + w * 0.14f, h * 0.9f), paint)
    }

    private fun drawApple(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        val body = Path().apply {
            moveTo(cx, h * 0.28f)
            cubicTo(cx + w * 0.28f, h * 0.28f, cx + w * 0.3f, h * 0.78f, cx, h * 0.82f)
            cubicTo(cx - w * 0.3f, h * 0.78f, cx - w * 0.28f, h * 0.28f, cx, h * 0.28f)
        }
        canvas.drawPath(body, paint)
        // dent
        canvas.drawArc(RectF(cx - w * 0.08f, h * 0.24f, cx + w * 0.08f, h * 0.36f), 200f, 140f, false, paint)
        // stem + leaf
        canvas.drawLine(cx, h * 0.28f, cx + w * 0.02f, h * 0.16f, paint)
        val leaf = Path().apply {
            moveTo(cx + w * 0.02f, h * 0.2f)
            quadTo(cx + w * 0.16f, h * 0.12f, cx + w * 0.14f, h * 0.24f)
            quadTo(cx + w * 0.08f, h * 0.26f, cx + w * 0.02f, h * 0.2f)
        }
        canvas.drawPath(leaf, paint)
        // shine
        canvas.drawArc(RectF(cx - w * 0.16f, h * 0.38f, cx - w * 0.04f, h * 0.55f), 200f, 80f, false, paint)
    }

    private fun drawStrawberry(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        val berry = Path().apply {
            moveTo(cx - w * 0.18f, h * 0.38f)
            cubicTo(cx - w * 0.22f, h * 0.7f, cx - w * 0.08f, h * 0.88f, cx, h * 0.9f)
            cubicTo(cx + w * 0.08f, h * 0.88f, cx + w * 0.22f, h * 0.7f, cx + w * 0.18f, h * 0.38f)
            close()
        }
        canvas.drawPath(berry, paint)
        // leaves
        for (i in -2..2) {
            val leaf = Path().apply {
                moveTo(cx, h * 0.38f)
                quadTo(cx + i * w * 0.06f, h * 0.22f, cx + i * w * 0.1f, h * 0.36f)
            }
            canvas.drawPath(leaf, paint)
        }
        // seeds
        for (row in 0..3) {
            for (col in 0..2) {
                val x = cx - w * 0.08f + col * w * 0.08f + (row % 2) * w * 0.04f
                val y = h * 0.48f + row * h * 0.08f
                canvas.drawLine(x, y, x + 6f, y + 8f, paint)
            }
        }
    }

    private fun drawIceCream(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        // scoops
        canvas.drawCircle(cx, h * 0.28f, w * 0.12f, paint)
        canvas.drawCircle(cx - w * 0.08f, h * 0.4f, w * 0.13f, paint)
        canvas.drawCircle(cx + w * 0.08f, h * 0.4f, w * 0.13f, paint)
        // cone
        val cone = Path().apply {
            moveTo(cx - w * 0.16f, h * 0.5f)
            lineTo(cx + w * 0.16f, h * 0.5f)
            lineTo(cx, h * 0.9f)
            close()
        }
        canvas.drawPath(cone, paint)
        // waffle lines
        canvas.drawLine(cx - w * 0.1f, h * 0.58f, cx + w * 0.06f, h * 0.72f, paint)
        canvas.drawLine(cx - w * 0.04f, h * 0.55f, cx + w * 0.1f, h * 0.68f, paint)
        canvas.drawLine(cx + w * 0.1f, h * 0.58f, cx - w * 0.06f, h * 0.72f, paint)
        // cherry
        canvas.drawCircle(cx + w * 0.02f, h * 0.16f, 10f, paint)
        canvas.drawLine(cx + w * 0.02f, h * 0.16f, cx + w * 0.08f, h * 0.08f, paint)
    }

    private fun drawMushroom(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawArc(RectF(cx - w * 0.28f, h * 0.22f, cx + w * 0.28f, h * 0.7f), 180f, 180f, false, paint)
        canvas.drawLine(cx - w * 0.28f, h * 0.46f, cx + w * 0.28f, h * 0.46f, paint)
        canvas.drawRoundRect(RectF(cx - w * 0.1f, h * 0.46f, cx + w * 0.1f, h * 0.82f), 16f, 16f, paint)
        // spots
        canvas.drawCircle(cx - w * 0.12f, h * 0.34f, 14f, paint)
        canvas.drawCircle(cx + w * 0.1f, h * 0.3f, 18f, paint)
        canvas.drawCircle(cx + w * 0.02f, h * 0.4f, 10f, paint)
        canvas.drawCircle(cx - w * 0.02f, h * 0.28f, 8f, paint)
    }

    private fun drawPlane(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val body = Path().apply {
            moveTo(w * 0.18f, h * 0.48f)
            quadTo(w * 0.35f, h * 0.38f, w * 0.7f, h * 0.42f)
            quadTo(w * 0.88f, h * 0.44f, w * 0.9f, h * 0.5f)
            quadTo(w * 0.88f, h * 0.56f, w * 0.7f, h * 0.58f)
            quadTo(w * 0.35f, h * 0.62f, w * 0.18f, h * 0.52f)
            close()
        }
        canvas.drawPath(body, paint)
        // wings
        canvas.drawOval(RectF(w * 0.4f, h * 0.28f, w * 0.62f, h * 0.48f), paint)
        canvas.drawOval(RectF(w * 0.4f, h * 0.52f, w * 0.62f, h * 0.72f), paint)
        // tail
        canvas.drawLine(w * 0.22f, h * 0.5f, w * 0.12f, h * 0.32f, paint)
        canvas.drawLine(w * 0.22f, h * 0.5f, w * 0.12f, h * 0.68f, paint)
        canvas.drawLine(w * 0.12f, h * 0.32f, w * 0.18f, h * 0.48f, paint)
        canvas.drawLine(w * 0.12f, h * 0.68f, w * 0.18f, h * 0.52f, paint)
        // windows
        canvas.drawCircle(w * 0.55f, h * 0.48f, 8f, paint)
        canvas.drawCircle(w * 0.65f, h * 0.48f, 8f, paint)
        canvas.drawCircle(w * 0.75f, h * 0.49f, 8f, paint)
        // propeller
        canvas.drawCircle(w * 0.9f, h * 0.5f, 6f, paint)
        canvas.drawLine(w * 0.9f, h * 0.5f, w * 0.9f, h * 0.38f, paint)
        canvas.drawLine(w * 0.9f, h * 0.5f, w * 0.9f, h * 0.62f, paint)
    }

    private fun drawSnail(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w * 0.55f
        // shell spiral
        canvas.drawCircle(cx, h * 0.48f, w * 0.18f, paint)
        canvas.drawCircle(cx, h * 0.48f, w * 0.12f, paint)
        canvas.drawCircle(cx, h * 0.48f, w * 0.06f, paint)
        canvas.drawArc(RectF(cx - w * 0.18f, h * 0.3f, cx + w * 0.18f, h * 0.66f), 40f, 280f, false, paint)
        // body
        val body = Path().apply {
            moveTo(cx - w * 0.16f, h * 0.62f)
            quadTo(w * 0.15f, h * 0.7f, w * 0.2f, h * 0.55f)
            quadTo(w * 0.22f, h * 0.45f, w * 0.28f, h * 0.42f)
        }
        canvas.drawPath(body, paint)
        canvas.drawCircle(w * 0.28f, h * 0.4f, w * 0.06f, paint)
        eyes(canvas, paint, w * 0.26f, h * 0.38f, w * 0.3f, h * 0.38f, 4f)
        // antennae
        canvas.drawLine(w * 0.26f, h * 0.36f, w * 0.22f, h * 0.26f, paint)
        canvas.drawLine(w * 0.3f, h * 0.36f, w * 0.34f, h * 0.26f, paint)
        canvas.drawCircle(w * 0.22f, h * 0.26f, 5f, paint)
        canvas.drawCircle(w * 0.34f, h * 0.26f, 5f, paint)
        canvas.drawLine(w * 0.18f, h * 0.72f, w * 0.7f, h * 0.72f, paint)
    }

    private fun drawWhale(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val body = Path().apply {
            moveTo(w * 0.15f, h * 0.55f)
            cubicTo(w * 0.2f, h * 0.35f, w * 0.55f, h * 0.28f, w * 0.72f, h * 0.45f)
            cubicTo(w * 0.82f, h * 0.52f, w * 0.78f, h * 0.68f, w * 0.6f, h * 0.7f)
            cubicTo(w * 0.35f, h * 0.74f, w * 0.18f, h * 0.68f, w * 0.15f, h * 0.55f)
        }
        canvas.drawPath(body, paint)
        // tail
        val tail = Path().apply {
            moveTo(w * 0.18f, h * 0.52f)
            quadTo(w * 0.05f, h * 0.35f, w * 0.12f, h * 0.48f)
            moveTo(w * 0.18f, h * 0.55f)
            quadTo(w * 0.05f, h * 0.72f, w * 0.12f, h * 0.58f)
        }
        canvas.drawPath(tail, paint)
        canvas.drawCircle(w * 0.62f, h * 0.48f, 8f, paint)
        canvas.drawArc(RectF(w * 0.55f, h * 0.52f, w * 0.7f, h * 0.62f), 20f, 120f, false, paint)
        // water spout
        canvas.drawLine(w * 0.55f, h * 0.35f, w * 0.55f, h * 0.2f, paint)
        canvas.drawArc(RectF(w * 0.48f, h * 0.12f, w * 0.62f, h * 0.24f), 200f, 140f, false, paint)
        // fin
        canvas.drawOval(RectF(w * 0.4f, h * 0.55f, w * 0.52f, h * 0.7f), paint)
    }

    private fun drawFox(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        // head diamond-ish
        val head = Path().apply {
            moveTo(cx, h * 0.22f)
            lineTo(cx + w * 0.18f, h * 0.42f)
            lineTo(cx, h * 0.55f)
            lineTo(cx - w * 0.18f, h * 0.42f)
            close()
        }
        canvas.drawPath(head, paint)
        // ears
        canvas.drawLine(cx - w * 0.12f, h * 0.3f, cx - w * 0.2f, h * 0.14f, paint)
        canvas.drawLine(cx - w * 0.2f, h * 0.14f, cx - w * 0.04f, h * 0.28f, paint)
        canvas.drawLine(cx + w * 0.12f, h * 0.3f, cx + w * 0.2f, h * 0.14f, paint)
        canvas.drawLine(cx + w * 0.2f, h * 0.14f, cx + w * 0.04f, h * 0.28f, paint)
        eyes(canvas, paint, cx - w * 0.06f, h * 0.38f, cx + w * 0.06f, h * 0.38f, 5f)
        canvas.drawCircle(cx, h * 0.46f, 5f, paint)
        // body
        canvas.drawOval(RectF(cx - w * 0.14f, h * 0.52f, cx + w * 0.14f, h * 0.82f), paint)
        // bushy tail
        val tail = Path().apply {
            moveTo(cx + w * 0.1f, h * 0.65f)
            cubicTo(cx + w * 0.35f, h * 0.55f, cx + w * 0.32f, h * 0.85f, cx + w * 0.12f, h * 0.78f)
        }
        canvas.drawPath(tail, paint)
        canvas.drawRoundRect(RectF(cx - w * 0.1f, h * 0.78f, cx - w * 0.04f, h * 0.92f), 8f, 8f, paint)
        canvas.drawRoundRect(RectF(cx + w * 0.04f, h * 0.78f, cx + w * 0.1f, h * 0.92f), 8f, 8f, paint)
    }

    private fun drawCupcake(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        // frosting swirl
        canvas.drawOval(RectF(cx - w * 0.2f, h * 0.28f, cx + w * 0.2f, h * 0.52f), paint)
        canvas.drawOval(RectF(cx - w * 0.14f, h * 0.2f, cx + w * 0.14f, h * 0.4f), paint)
        canvas.drawCircle(cx, h * 0.22f, 10f, paint)
        // wrapper
        val wrap = Path().apply {
            moveTo(cx - w * 0.18f, h * 0.48f)
            lineTo(cx + w * 0.18f, h * 0.48f)
            lineTo(cx + w * 0.12f, h * 0.82f)
            lineTo(cx - w * 0.12f, h * 0.82f)
            close()
        }
        canvas.drawPath(wrap, paint)
        for (i in 0..4) {
            val x = cx - w * 0.14f + i * w * 0.07f
            canvas.drawLine(x, h * 0.5f, cx - w * 0.08f + i * w * 0.04f, h * 0.8f, paint)
        }
        // cherry
        canvas.drawCircle(cx + w * 0.02f, h * 0.16f, 12f, paint)
        canvas.drawLine(cx + w * 0.02f, h * 0.16f, cx + w * 0.08f, h * 0.08f, paint)
    }

    private fun drawTeddy(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawCircle(cx, h * 0.32f, w * 0.14f, paint)
        canvas.drawCircle(cx - w * 0.14f, h * 0.22f, w * 0.06f, paint)
        canvas.drawCircle(cx + w * 0.14f, h * 0.22f, w * 0.06f, paint)
        eyes(canvas, paint, cx - w * 0.05f, h * 0.3f, cx + w * 0.05f, h * 0.3f, 5f)
        canvas.drawOval(RectF(cx - w * 0.04f, h * 0.35f, cx + w * 0.04f, h * 0.42f), paint)
        smile(canvas, paint, cx, h * 0.4f, w * 0.05f, w * 0.03f)
        canvas.drawOval(RectF(cx - w * 0.16f, h * 0.46f, cx + w * 0.16f, h * 0.78f), paint)
        canvas.drawCircle(cx - w * 0.2f, h * 0.55f, w * 0.07f, paint)
        canvas.drawCircle(cx + w * 0.2f, h * 0.55f, w * 0.07f, paint)
        canvas.drawCircle(cx - w * 0.1f, h * 0.82f, w * 0.07f, paint)
        canvas.drawCircle(cx + w * 0.1f, h * 0.82f, w * 0.07f, paint)
        // belly patch
        canvas.drawOval(RectF(cx - w * 0.08f, h * 0.55f, cx + w * 0.08f, h * 0.7f), paint)
    }

    private fun drawGoldfish(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val body = Path().apply {
            moveTo(w * 0.25f, h * 0.5f)
            cubicTo(w * 0.35f, h * 0.28f, w * 0.7f, h * 0.28f, w * 0.78f, h * 0.5f)
            cubicTo(w * 0.7f, h * 0.72f, w * 0.35f, h * 0.72f, w * 0.25f, h * 0.5f)
        }
        canvas.drawPath(body, paint)
        val tail = Path().apply {
            moveTo(w * 0.28f, h * 0.5f)
            lineTo(w * 0.12f, h * 0.32f)
            quadTo(w * 0.2f, h * 0.5f, w * 0.12f, h * 0.68f)
            close()
        }
        canvas.drawPath(tail, paint)
        canvas.drawCircle(w * 0.62f, h * 0.46f, 8f, paint)
        canvas.drawArc(RectF(w * 0.55f, h * 0.5f, w * 0.68f, h * 0.6f), 20f, 120f, false, paint)
        // fins
        canvas.drawOval(RectF(w * 0.45f, h * 0.3f, w * 0.58f, h * 0.42f), paint)
        canvas.drawOval(RectF(w * 0.45f, h * 0.58f, w * 0.58f, h * 0.7f), paint)
        // bubbles
        canvas.drawCircle(w * 0.82f, h * 0.35f, 10f, paint)
        canvas.drawCircle(w * 0.88f, h * 0.28f, 6f, paint)
    }

    private fun drawCactus(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawRoundRect(RectF(cx - w * 0.1f, h * 0.28f, cx + w * 0.1f, h * 0.78f), 40f, 40f, paint)
        canvas.drawRoundRect(RectF(cx - w * 0.28f, h * 0.4f, cx - w * 0.08f, h * 0.55f), 30f, 30f, paint)
        canvas.drawRoundRect(RectF(cx - w * 0.28f, h * 0.28f, cx - w * 0.16f, h * 0.55f), 30f, 30f, paint)
        canvas.drawRoundRect(RectF(cx + w * 0.08f, h * 0.48f, cx + w * 0.28f, h * 0.62f), 30f, 30f, paint)
        canvas.drawRoundRect(RectF(cx + w * 0.16f, h * 0.35f, cx + w * 0.28f, h * 0.62f), 30f, 30f, paint)
        // pot
        val pot = Path().apply {
            moveTo(cx - w * 0.18f, h * 0.78f)
            lineTo(cx + w * 0.18f, h * 0.78f)
            lineTo(cx + w * 0.14f, h * 0.92f)
            lineTo(cx - w * 0.14f, h * 0.92f)
            close()
        }
        canvas.drawPath(pot, paint)
        canvas.drawLine(cx - w * 0.2f, h * 0.78f, cx + w * 0.2f, h * 0.78f, paint)
        // face
        eyes(canvas, paint, cx - w * 0.04f, h * 0.5f, cx + w * 0.04f, h * 0.5f, 5f)
        smile(canvas, paint, cx, h * 0.55f, w * 0.05f, w * 0.03f)
    }

    private fun drawRainbow(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        val cy = h * 0.7f
        for (i in 0..4) {
            val inset = i * w * 0.045f
            canvas.drawArc(
                RectF(cx - w * 0.38f + inset, cy - w * 0.38f + inset, cx + w * 0.38f - inset, cy + w * 0.38f - inset),
                200f, 140f, false, paint
            )
        }
        // clouds
        canvas.drawCircle(w * 0.22f, h * 0.68f, w * 0.07f, paint)
        canvas.drawCircle(w * 0.28f, h * 0.64f, w * 0.08f, paint)
        canvas.drawCircle(w * 0.34f, h * 0.7f, w * 0.07f, paint)
        canvas.drawCircle(w * 0.66f, h * 0.7f, w * 0.07f, paint)
        canvas.drawCircle(w * 0.72f, h * 0.64f, w * 0.08f, paint)
        canvas.drawCircle(w * 0.78f, h * 0.7f, w * 0.07f, paint)
        // sun
        canvas.drawCircle(w * 0.78f, h * 0.28f, w * 0.07f, paint)
        for (i in 0 until 8) {
            val a = Math.toRadians((i * 45).toDouble())
            val x1 = w * 0.78f + (cos(a) * w * 0.09).toFloat()
            val y1 = h * 0.28f + (sin(a) * w * 0.09).toFloat()
            val x2 = w * 0.78f + (cos(a) * w * 0.13).toFloat()
            val y2 = h * 0.28f + (sin(a) * w * 0.13).toFloat()
            canvas.drawLine(x1, y1, x2, y2, paint)
        }
    }
}
