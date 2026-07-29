package com.inkboard.app.data.lesson

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF

/**
 * 马戏团角色 · 涂色本风格线稿（参考用户提供的合影构图与造型特征，程序重绘，非原图拷贝）。
 */
object TadcColorBookArt {

    fun tryDraw(key: String, canvas: Canvas, w: Int, h: Int, paint: Paint): Boolean {
        if (!key.startsWith("tadc_")) return false
        val ink = Paint(paint).apply {
            strokeWidth = (w / 75f).coerceIn(4f, 16f)
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
            style = Paint.Style.STROKE
        }
        when {
            key.contains("cast") || key.contains("group") -> drawCast(canvas, w, h, ink)
            key.contains("pomni") -> drawPomni(canvas, w, h, ink, key)
            key.contains("jax") -> drawJax(canvas, w, h, ink)
            key.contains("ragatha") -> drawRagatha(canvas, w, h, ink)
            key.contains("caine") -> drawCaine(canvas, w, h, ink)
            key.contains("kinger") -> drawKinger(canvas, w, h, ink)
            key.contains("gangle") -> drawGangle(canvas, w, h, ink)
            key.contains("zooble") -> drawZooble(canvas, w, h, ink)
            key.contains("kaufmo") -> drawKaufmo(canvas, w, h, ink)
            key.contains("bubble") -> drawBubble(canvas, w, h, ink)
            else -> return false
        }
        return true
    }

    private fun stepOf(key: String): Int {
        val match = Regex("step(\\d+)$").find(key) ?: return 0
        return match.groupValues[1].toIntOrNull() ?: 0
    }

    private fun include(step: Int, from: Int): Boolean = step == 0 || step >= from

    /** 合影：金戈、拉加莎、杰克斯、凯恩、帕姆尼、泡泡、卡夫莫、甘戈、佐布尔 */
    private fun drawCast(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        // ground line
        canvas.drawLine(w * 0.04f, h * 0.9f, w * 0.96f, h * 0.9f, paint)
        drawKingerAt(canvas, paint, w * 0.08f, h * 0.22f, w * 0.11f, h * 0.68f)
        drawRagathaAt(canvas, paint, w * 0.18f, h * 0.28f, w * 0.12f, h * 0.62f)
        drawJaxAt(canvas, paint, w * 0.30f, h * 0.18f, w * 0.12f, h * 0.72f)
        drawCaineAt(canvas, paint, w * 0.42f, h * 0.08f, w * 0.14f, h * 0.55f)
        drawPomniAt(canvas, paint, w * 0.52f, h * 0.28f, w * 0.13f, h * 0.62f)
        drawBubbleAt(canvas, paint, w * 0.64f, h * 0.12f, w * 0.08f)
        drawKaufmoAt(canvas, paint, w * 0.68f, h * 0.2f, w * 0.11f, h * 0.7f)
        drawGangleAt(canvas, paint, w * 0.80f, h * 0.28f, w * 0.1f, h * 0.62f)
        drawZoobleAt(canvas, paint, w * 0.90f, h * 0.3f, w * 0.1f, h * 0.6f)
    }

    private fun drawPomni(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        val step = stepOf(key)
        if (step == 0) {
            drawPomniAt(canvas, paint, w * 0.5f, h * 0.1f, w * 0.7f, h * 0.82f)
            return
        }
        val cx = w / 2f
        if (include(step, 1)) {
            canvas.drawOval(RectF(cx - w * 0.16f, h * 0.32f, cx + w * 0.16f, h * 0.58f), paint)
        }
        if (include(step, 2)) {
            val hat = Path().apply {
                moveTo(cx - w * 0.14f, h * 0.36f)
                lineTo(cx - w * 0.28f, h * 0.1f)
                lineTo(cx - w * 0.02f, h * 0.32f)
                lineTo(cx + w * 0.02f, h * 0.32f)
                lineTo(cx + w * 0.28f, h * 0.1f)
                lineTo(cx + w * 0.14f, h * 0.36f)
                close()
            }
            canvas.drawPath(hat, paint)
            canvas.drawCircle(cx - w * 0.28f, h * 0.1f, w * 0.035f, paint)
            canvas.drawCircle(cx + w * 0.28f, h * 0.1f, w * 0.035f, paint)
            canvas.drawCircle(cx, h * 0.3f, w * 0.03f, paint)
        }
        if (include(step, 3)) {
            canvas.drawOval(RectF(cx - w * 0.12f, h * 0.38f, cx - w * 0.02f, h * 0.52f), paint)
            canvas.drawOval(RectF(cx + w * 0.02f, h * 0.38f, cx + w * 0.12f, h * 0.52f), paint)
            canvas.drawCircle(cx - w * 0.07f, h * 0.46f, w * 0.02f, paint)
            canvas.drawCircle(cx + w * 0.07f, h * 0.46f, w * 0.02f, paint)
            canvas.drawArc(RectF(cx - w * 0.05f, h * 0.5f, cx + w * 0.05f, h * 0.56f), 20f, 140f, false, paint)
        }
        if (include(step, 4)) {
            for (i in 0..5) {
                val x = cx - w * 0.15f + i * w * 0.06f
                canvas.drawCircle(x, h * 0.6f, w * 0.035f, paint)
            }
            canvas.drawRoundRect(RectF(cx - w * 0.12f, h * 0.62f, cx + w * 0.12f, h * 0.82f), 20f, 20f, paint)
            canvas.drawLine(cx - w * 0.12f, h * 0.68f, cx - w * 0.22f, h * 0.8f, paint)
            canvas.drawLine(cx + w * 0.12f, h * 0.68f, cx + w * 0.22f, h * 0.8f, paint)
            canvas.drawLine(cx - w * 0.05f, h * 0.82f, cx - w * 0.07f, h * 0.92f, paint)
            canvas.drawLine(cx + w * 0.05f, h * 0.82f, cx + w * 0.07f, h * 0.92f, paint)
        }
    }

    private fun drawPomniAt(
        canvas: Canvas,
        paint: Paint,
        cx: Float,
        top: Float,
        bw: Float,
        bh: Float
    ) {
        val headTop = top + bh * 0.18f
        val headR = bw * 0.28f
        // jester hat — two points + middle pom
        val hat = Path().apply {
            moveTo(cx - bw * 0.22f, headTop + bh * 0.08f)
            lineTo(cx - bw * 0.42f, top)
            lineTo(cx - bw * 0.05f, headTop + bh * 0.05f)
            lineTo(cx + bw * 0.05f, headTop + bh * 0.05f)
            lineTo(cx + bw * 0.42f, top)
            lineTo(cx + bw * 0.22f, headTop + bh * 0.08f)
            close()
        }
        canvas.drawPath(hat, paint)
        canvas.drawCircle(cx - bw * 0.42f, top, bw * 0.06f, paint)
        canvas.drawCircle(cx + bw * 0.42f, top, bw * 0.06f, paint)
        canvas.drawCircle(cx, headTop, bw * 0.05f, paint)
        // head
        canvas.drawOval(
            RectF(cx - headR, headTop, cx + headR, headTop + bh * 0.38f),
            paint
        )
        // huge eyes
        canvas.drawOval(
            RectF(cx - bw * 0.2f, headTop + bh * 0.1f, cx - bw * 0.02f, headTop + bh * 0.28f),
            paint
        )
        canvas.drawOval(
            RectF(cx + bw * 0.02f, headTop + bh * 0.1f, cx + bw * 0.2f, headTop + bh * 0.28f),
            paint
        )
        canvas.drawCircle(cx - bw * 0.11f, headTop + bh * 0.2f, bw * 0.035f, paint)
        canvas.drawCircle(cx + bw * 0.11f, headTop + bh * 0.2f, bw * 0.035f, paint)
        // worried mouth
        canvas.drawArc(
            RectF(cx - bw * 0.08f, headTop + bh * 0.26f, cx + bw * 0.08f, headTop + bh * 0.34f),
            20f, 140f, false, paint
        )
        // ruffle collar (scalloped)
        val collarY = headTop + bh * 0.36f
        for (i in 0..6) {
            val x = cx - bw * 0.28f + i * bw * 0.09f
            canvas.drawCircle(x, collarY, bw * 0.055f, paint)
        }
        // body jester suit
        canvas.drawRoundRect(
            RectF(cx - bw * 0.2f, collarY + bh * 0.02f, cx + bw * 0.2f, top + bh * 0.78f),
            18f, 18f, paint
        )
        canvas.drawLine(cx, collarY + bh * 0.05f, cx, top + bh * 0.78f, paint)
        // arms
        canvas.drawLine(cx - bw * 0.2f, collarY + bh * 0.12f, cx - bw * 0.38f, collarY + bh * 0.35f, paint)
        canvas.drawLine(cx + bw * 0.2f, collarY + bh * 0.12f, cx + bw * 0.38f, collarY + bh * 0.35f, paint)
        canvas.drawCircle(cx - bw * 0.38f, collarY + bh * 0.35f, bw * 0.05f, paint)
        canvas.drawCircle(cx + bw * 0.38f, collarY + bh * 0.35f, bw * 0.05f, paint)
        // legs
        canvas.drawLine(cx - bw * 0.08f, top + bh * 0.78f, cx - bw * 0.12f, top + bh * 0.98f, paint)
        canvas.drawLine(cx + bw * 0.08f, top + bh * 0.78f, cx + bw * 0.12f, top + bh * 0.98f, paint)
        canvas.drawOval(
            RectF(cx - bw * 0.18f, top + bh * 0.94f, cx - bw * 0.04f, top + bh * 1.02f),
            paint
        )
        canvas.drawOval(
            RectF(cx + bw * 0.04f, top + bh * 0.94f, cx + bw * 0.18f, top + bh * 1.02f),
            paint
        )
    }

    private fun drawJax(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        drawJaxAt(canvas, paint, w * 0.5f, h * 0.06f, w * 0.55f, h * 0.88f)
    }

    private fun drawJaxAt(canvas: Canvas, paint: Paint, cx: Float, top: Float, bw: Float, bh: Float) {
        // long ears
        canvas.drawOval(RectF(cx - bw * 0.32f, top, cx - bw * 0.08f, top + bh * 0.35f), paint)
        canvas.drawOval(RectF(cx + bw * 0.08f, top, cx + bw * 0.32f, top + bh * 0.35f), paint)
        canvas.drawOval(RectF(cx - bw * 0.26f, top + bh * 0.04f, cx - bw * 0.14f, top + bh * 0.3f), paint)
        canvas.drawOval(RectF(cx + bw * 0.14f, top + bh * 0.04f, cx + bw * 0.26f, top + bh * 0.3f), paint)
        // tall head
        canvas.drawOval(
            RectF(cx - bw * 0.22f, top + bh * 0.18f, cx + bw * 0.22f, top + bh * 0.48f),
            paint
        )
        canvas.drawCircle(cx - bw * 0.08f, top + bh * 0.3f, bw * 0.035f, paint)
        canvas.drawCircle(cx + bw * 0.08f, top + bh * 0.3f, bw * 0.035f, paint)
        // smirk
        canvas.drawArc(
            RectF(cx - bw * 0.12f, top + bh * 0.34f, cx + bw * 0.12f, top + bh * 0.44f),
            10f, 150f, false, paint
        )
        // overalls body
        canvas.drawRoundRect(
            RectF(cx - bw * 0.2f, top + bh * 0.46f, cx + bw * 0.2f, top + bh * 0.82f),
            12f, 12f, paint
        )
        canvas.drawLine(cx - bw * 0.12f, top + bh * 0.46f, cx - bw * 0.12f, top + bh * 0.55f, paint)
        canvas.drawLine(cx + bw * 0.12f, top + bh * 0.46f, cx + bw * 0.12f, top + bh * 0.55f, paint)
        canvas.drawLine(cx - bw * 0.16f, top + bh * 0.55f, cx + bw * 0.16f, top + bh * 0.55f, paint)
        canvas.drawCircle(cx, top + bh * 0.58f, bw * 0.03f, paint)
        // arms on hips vibe
        canvas.drawLine(cx - bw * 0.2f, top + bh * 0.52f, cx - bw * 0.36f, top + bh * 0.7f, paint)
        canvas.drawLine(cx + bw * 0.2f, top + bh * 0.52f, cx + bw * 0.36f, top + bh * 0.7f, paint)
        canvas.drawLine(cx - bw * 0.08f, top + bh * 0.82f, cx - bw * 0.1f, top + bh * 0.98f, paint)
        canvas.drawLine(cx + bw * 0.08f, top + bh * 0.82f, cx + bw * 0.1f, top + bh * 0.98f, paint)
    }

    private fun drawRagatha(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        drawRagathaAt(canvas, paint, w * 0.5f, h * 0.12f, w * 0.6f, h * 0.8f)
    }

    private fun drawRagathaAt(canvas: Canvas, paint: Paint, cx: Float, top: Float, bw: Float, bh: Float) {
        // yarn hair curls
        for (i in -3..3) {
            canvas.drawCircle(cx + i * bw * 0.08f, top + bh * 0.12f, bw * 0.07f, paint)
        }
        for (i in -2..2) {
            canvas.drawCircle(cx + i * bw * 0.09f, top + bh * 0.02f, bw * 0.06f, paint)
        }
        // bow
        val bow = Path().apply {
            moveTo(cx, top + bh * 0.08f)
            lineTo(cx - bw * 0.12f, top)
            lineTo(cx - bw * 0.12f, top + bh * 0.14f)
            close()
            moveTo(cx, top + bh * 0.08f)
            lineTo(cx + bw * 0.12f, top)
            lineTo(cx + bw * 0.12f, top + bh * 0.14f)
            close()
        }
        canvas.drawPath(bow, paint)
        canvas.drawCircle(cx, top + bh * 0.22f, bw * 0.2f, paint)
        // button eye + normal eye
        canvas.drawCircle(cx - bw * 0.07f, top + bh * 0.2f, bw * 0.045f, paint)
        canvas.drawLine(cx - bw * 0.1f, top + bh * 0.17f, cx - bw * 0.04f, top + bh * 0.23f, paint)
        canvas.drawLine(cx - bw * 0.04f, top + bh * 0.17f, cx - bw * 0.1f, top + bh * 0.23f, paint)
        canvas.drawCircle(cx + bw * 0.07f, top + bh * 0.2f, bw * 0.04f, paint)
        canvas.drawArc(
            RectF(cx - bw * 0.08f, top + bh * 0.24f, cx + bw * 0.08f, top + bh * 0.34f),
            20f, 140f, false, paint
        )
        // patched dress
        val dress = Path().apply {
            moveTo(cx - bw * 0.14f, top + bh * 0.38f)
            lineTo(cx + bw * 0.14f, top + bh * 0.38f)
            lineTo(cx + bw * 0.28f, top + bh * 0.92f)
            lineTo(cx - bw * 0.28f, top + bh * 0.92f)
            close()
        }
        canvas.drawPath(dress, paint)
        canvas.drawRect(cx - bw * 0.06f, top + bh * 0.5f, cx + bw * 0.06f, top + bh * 0.62f, paint)
        canvas.drawLine(cx - bw * 0.14f, top + bh * 0.42f, cx - bw * 0.28f, top + bh * 0.58f, paint)
        canvas.drawLine(cx + bw * 0.14f, top + bh * 0.42f, cx + bw * 0.28f, top + bh * 0.58f, paint)
        // stitch marks
        canvas.drawLine(cx + bw * 0.1f, top + bh * 0.7f, cx + bw * 0.18f, top + bh * 0.78f, paint)
        canvas.drawLine(cx + bw * 0.1f, top + bh * 0.78f, cx + bw * 0.18f, top + bh * 0.7f, paint)
    }

    private fun drawCaine(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        drawCaineAt(canvas, paint, w * 0.5f, h * 0.08f, w * 0.7f, h * 0.75f)
    }

    private fun drawCaineAt(canvas: Canvas, paint: Paint, cx: Float, top: Float, bw: Float, bh: Float) {
        // top hat
        canvas.drawRect(cx - bw * 0.14f, top, cx + bw * 0.14f, top + bh * 0.22f, paint)
        canvas.drawRect(cx - bw * 0.22f, top + bh * 0.2f, cx + bw * 0.22f, top + bh * 0.26f, paint)
        // denture / jaw head
        canvas.drawOval(
            RectF(cx - bw * 0.32f, top + bh * 0.24f, cx + bw * 0.32f, top + bh * 0.58f),
            paint
        )
        // teeth grid
        for (i in 0..6) {
            val x = cx - bw * 0.24f + i * bw * 0.07f
            canvas.drawRect(x, top + bh * 0.36f, x + bw * 0.055f, top + bh * 0.5f, paint)
        }
        // eyes inside mouth area
        canvas.drawCircle(cx - bw * 0.1f, top + bh * 0.34f, bw * 0.055f, paint)
        canvas.drawCircle(cx + bw * 0.1f, top + bh * 0.34f, bw * 0.055f, paint)
        canvas.drawCircle(cx - bw * 0.1f, top + bh * 0.34f, bw * 0.02f, paint)
        canvas.drawCircle(cx + bw * 0.1f, top + bh * 0.34f, bw * 0.02f, paint)
        // tuxedo body
        canvas.drawOval(
            RectF(cx - bw * 0.18f, top + bh * 0.55f, cx + bw * 0.18f, top + bh * 0.95f),
            paint
        )
        canvas.drawLine(cx, top + bh * 0.58f, cx, top + bh * 0.9f, paint)
        // bow tie
        val bow = Path().apply {
            moveTo(cx, top + bh * 0.56f)
            lineTo(cx - bw * 0.1f, top + bh * 0.52f)
            lineTo(cx - bw * 0.1f, top + bh * 0.6f)
            close()
            moveTo(cx, top + bh * 0.56f)
            lineTo(cx + bw * 0.1f, top + bh * 0.52f)
            lineTo(cx + bw * 0.1f, top + bh * 0.6f)
            close()
        }
        canvas.drawPath(bow, paint)
        // outstretched arms
        canvas.drawLine(cx - bw * 0.18f, top + bh * 0.62f, cx - bw * 0.45f, top + bh * 0.48f, paint)
        canvas.drawLine(cx + bw * 0.18f, top + bh * 0.62f, cx + bw * 0.45f, top + bh * 0.48f, paint)
        canvas.drawCircle(cx - bw * 0.45f, top + bh * 0.48f, bw * 0.05f, paint)
        canvas.drawCircle(cx + bw * 0.45f, top + bh * 0.48f, bw * 0.05f, paint)
    }

    private fun drawKinger(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        drawKingerAt(canvas, paint, w * 0.5f, h * 0.08f, w * 0.55f, h * 0.85f)
    }

    private fun drawKingerAt(canvas: Canvas, paint: Paint, cx: Float, top: Float, bw: Float, bh: Float) {
        // cross crown
        canvas.drawRect(cx - bw * 0.05f, top, cx + bw * 0.05f, top + bh * 0.18f, paint)
        canvas.drawRect(cx - bw * 0.12f, top + bh * 0.05f, cx + bw * 0.12f, top + bh * 0.12f, paint)
        // chess piece head (wide eyes)
        canvas.drawOval(
            RectF(cx - bw * 0.22f, top + bh * 0.16f, cx + bw * 0.22f, top + bh * 0.48f),
            paint
        )
        canvas.drawOval(
            RectF(cx - bw * 0.14f, top + bh * 0.26f, cx - bw * 0.02f, top + bh * 0.4f),
            paint
        )
        canvas.drawOval(
            RectF(cx + bw * 0.02f, top + bh * 0.26f, cx + bw * 0.14f, top + bh * 0.4f),
            paint
        )
        canvas.drawCircle(cx - bw * 0.08f, top + bh * 0.34f, bw * 0.025f, paint)
        canvas.drawCircle(cx + bw * 0.08f, top + bh * 0.34f, bw * 0.025f, paint)
        // collar rings
        canvas.drawOval(
            RectF(cx - bw * 0.26f, top + bh * 0.45f, cx + bw * 0.26f, top + bh * 0.58f),
            paint
        )
        canvas.drawOval(
            RectF(cx - bw * 0.22f, top + bh * 0.52f, cx + bw * 0.22f, top + bh * 0.62f),
            paint
        )
        // robe
        canvas.drawRoundRect(
            RectF(cx - bw * 0.2f, top + bh * 0.58f, cx + bw * 0.2f, top + bh * 0.95f),
            16f, 16f, paint
        )
        canvas.drawLine(cx - bw * 0.2f, top + bh * 0.65f, cx - bw * 0.32f, top + bh * 0.8f, paint)
        canvas.drawLine(cx + bw * 0.2f, top + bh * 0.65f, cx + bw * 0.32f, top + bh * 0.8f, paint)
    }

    private fun drawGangle(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        drawGangleAt(canvas, paint, w * 0.5f, h * 0.12f, w * 0.55f, h * 0.8f)
    }

    private fun drawGangleAt(canvas: Canvas, paint: Paint, cx: Float, top: Float, bw: Float, bh: Float) {
        // comedy mask face
        canvas.drawOval(
            RectF(cx - bw * 0.2f, top + bh * 0.05f, cx + bw * 0.2f, top + bh * 0.35f),
            paint
        )
        canvas.drawCircle(cx - bw * 0.08f, top + bh * 0.16f, bw * 0.03f, paint)
        canvas.drawCircle(cx + bw * 0.08f, top + bh * 0.16f, bw * 0.03f, paint)
        canvas.drawArc(
            RectF(cx - bw * 0.1f, top + bh * 0.18f, cx + bw * 0.1f, top + bh * 0.3f),
            20f, 140f, false, paint
        )
        // ribbon loops body
        canvas.drawOval(
            RectF(cx - bw * 0.12f, top + bh * 0.32f, cx + bw * 0.12f, top + bh * 0.55f),
            paint
        )
        canvas.drawOval(
            RectF(cx - bw * 0.28f, top + bh * 0.45f, cx - bw * 0.02f, top + bh * 0.85f),
            paint
        )
        canvas.drawOval(
            RectF(cx + bw * 0.02f, top + bh * 0.45f, cx + bw * 0.28f, top + bh * 0.85f),
            paint
        )
        canvas.drawOval(
            RectF(cx - bw * 0.08f, top + bh * 0.7f, cx + bw * 0.08f, top + bh * 0.95f),
            paint
        )
    }

    private fun drawZooble(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        drawZoobleAt(canvas, paint, w * 0.5f, h * 0.1f, w * 0.55f, h * 0.82f)
    }

    private fun drawZoobleAt(canvas: Canvas, paint: Paint, cx: Float, top: Float, bw: Float, bh: Float) {
        // mismatched toy parts
        canvas.drawCircle(cx, top + bh * 0.08f, bw * 0.06f, paint)
        canvas.drawLine(cx, top + bh * 0.14f, cx, top + bh * 0.22f, paint)
        canvas.drawRoundRect(
            RectF(cx - bw * 0.14f, top + bh * 0.2f, cx + bw * 0.14f, top + bh * 0.42f),
            10f, 10f, paint
        )
        canvas.drawCircle(cx - bw * 0.06f, top + bh * 0.3f, bw * 0.03f, paint)
        canvas.drawCircle(cx + bw * 0.06f, top + bh * 0.3f, bw * 0.03f, paint)
        // different arm shapes
        canvas.drawCircle(cx - bw * 0.28f, top + bh * 0.35f, bw * 0.1f, paint)
        canvas.drawRoundRect(
            RectF(cx + bw * 0.18f, top + bh * 0.28f, cx + bw * 0.36f, top + bh * 0.48f),
            8f, 8f, paint
        )
        canvas.drawOval(
            RectF(cx - bw * 0.18f, top + bh * 0.42f, cx + bw * 0.18f, top + bh * 0.72f),
            paint
        )
        // odd legs
        canvas.drawLine(cx - bw * 0.08f, top + bh * 0.72f, cx - bw * 0.16f, top + bh * 0.95f, paint)
        canvas.drawRoundRect(
            RectF(cx + bw * 0.04f, top + bh * 0.72f, cx + bw * 0.16f, top + bh * 0.95f),
            10f, 10f, paint
        )
        canvas.drawCircle(cx - bw * 0.16f, top + bh * 0.95f, bw * 0.05f, paint)
    }

    private fun drawKaufmo(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        drawKaufmoAt(canvas, paint, w * 0.5f, h * 0.06f, w * 0.55f, h * 0.88f)
    }

    private fun drawKaufmoAt(canvas: Canvas, paint: Paint, cx: Float, top: Float, bw: Float, bh: Float) {
        // tall pointed clown hat
        val hat = Path().apply {
            moveTo(cx - bw * 0.16f, top + bh * 0.22f)
            lineTo(cx, top)
            lineTo(cx + bw * 0.16f, top + bh * 0.22f)
            close()
        }
        canvas.drawPath(hat, paint)
        canvas.drawCircle(cx, top, bw * 0.05f, paint)
        // hair tufts
        canvas.drawCircle(cx - bw * 0.22f, top + bh * 0.24f, bw * 0.08f, paint)
        canvas.drawCircle(cx + bw * 0.22f, top + bh * 0.24f, bw * 0.08f, paint)
        canvas.drawCircle(cx, top + bh * 0.32f, bw * 0.18f, paint)
        canvas.drawCircle(cx - bw * 0.07f, top + bh * 0.3f, bw * 0.035f, paint)
        canvas.drawCircle(cx + bw * 0.07f, top + bh * 0.3f, bw * 0.035f, paint)
        canvas.drawOval(
            RectF(cx - bw * 0.05f, top + bh * 0.34f, cx + bw * 0.05f, top + bh * 0.4f),
            paint
        )
        canvas.drawArc(
            RectF(cx - bw * 0.1f, top + bh * 0.38f, cx + bw * 0.1f, top + bh * 0.48f),
            20f, 140f, false, paint
        )
        // big ruffle
        for (i in 0..7) {
            val x = cx - bw * 0.28f + i * bw * 0.08f
            canvas.drawCircle(x, top + bh * 0.5f, bw * 0.055f, paint)
        }
        canvas.drawRoundRect(
            RectF(cx - bw * 0.16f, top + bh * 0.55f, cx + bw * 0.16f, top + bh * 0.88f),
            14f, 14f, paint
        )
        canvas.drawLine(cx - bw * 0.16f, top + bh * 0.6f, cx - bw * 0.3f, top + bh * 0.75f, paint)
        canvas.drawLine(cx + bw * 0.16f, top + bh * 0.6f, cx + bw * 0.3f, top + bh * 0.75f, paint)
        canvas.drawLine(cx - bw * 0.06f, top + bh * 0.88f, cx - bw * 0.08f, top + bh * 0.98f, paint)
        canvas.drawLine(cx + bw * 0.06f, top + bh * 0.88f, cx + bw * 0.08f, top + bh * 0.98f, paint)
    }

    private fun drawBubble(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        drawBubbleAt(canvas, paint, w * 0.5f, h * 0.35f, w * 0.35f)
    }

    private fun drawBubbleAt(canvas: Canvas, paint: Paint, cx: Float, cy: Float, size: Float) {
        canvas.drawCircle(cx, cy, size * 0.45f, paint)
        // highlight
        canvas.drawArc(
            RectF(cx - size * 0.28f, cy - size * 0.28f, cx - size * 0.05f, cy - size * 0.05f),
            200f, 80f, false, paint
        )
        // sharp grin
        canvas.drawArc(
            RectF(cx - size * 0.28f, cy - size * 0.05f, cx + size * 0.28f, cy + size * 0.35f),
            15f, 150f, false, paint
        )
        for (i in 0..5) {
            val x = cx - size * 0.2f + i * size * 0.08f
            canvas.drawLine(x, cy + size * 0.05f, x + size * 0.02f, cy + size * 0.22f, paint)
        }
        canvas.drawCircle(cx - size * 0.12f, cy - size * 0.08f, size * 0.05f, paint)
        canvas.drawCircle(cx + size * 0.12f, cy - size * 0.08f, size * 0.05f, paint)
    }
}
