package com.inkboard.app.data.lesson

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

/**
 * Simplified fan-style line art for pop-culture themed lessons.
 * Geometric silhouettes only — not official artwork.
 */
object CharacterLineArt {

    fun tryDraw(key: String, canvas: Canvas, w: Int, h: Int, paint: Paint): Boolean {
        return when {
            key.startsWith("tadc_") -> {
                if (!TadcColorBookArt.tryDraw(key, canvas, w, h, paint)) {
                    drawTadc(canvas, w, h, paint, key)
                }
                true
            }
            key.startsWith("delta_") -> {
                drawDelta(canvas, w, h, paint, key); true
            }
            key.startsWith("mv_") -> {
                drawMarvel(canvas, w, h, paint, key); true
            }
            key.startsWith("ds_") -> {
                drawDisney(canvas, w, h, paint, key); true
            }
            else -> false
        }
    }

    private fun stepOf(key: String): Int {
        val match = Regex("step(\\d+)$").find(key) ?: return 0
        return match.groupValues[1].toIntOrNull() ?: 0
    }

    private fun include(step: Int, from: Int): Boolean = step == 0 || step >= from

    private fun drawTadc(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        when {
            key.contains("pomni") -> drawPomni(canvas, w, h, paint, key)
            key.contains("jax") -> drawJax(canvas, w, h, paint)
            key.contains("ragatha") -> drawRagatha(canvas, w, h, paint)
            key.contains("caine") -> drawCaine(canvas, w, h, paint)
            key.contains("kinger") -> drawKinger(canvas, w, h, paint)
            key.contains("gangle") -> drawGangle(canvas, w, h, paint)
            key.contains("zooble") -> drawZooble(canvas, w, h, paint)
            key.contains("ribbit") -> drawRibbit(canvas, w, h, paint)
            key.contains("kaufmo") -> drawKaufmo(canvas, w, h, paint)
            key.contains("bubble") -> drawBubble(canvas, w, h, paint)
            key.contains("queenie") -> drawQueenie(canvas, w, h, paint)
            key.contains("scratch") -> drawScratch(canvas, w, h, paint)
            key.contains("gummigoo") -> drawGummigoo(canvas, w, h, paint)
            key.contains("orbsman") -> drawOrbsman(canvas, w, h, paint)
            key.contains("abstract") -> drawAbstracted(canvas, w, h, paint)
            key.contains("gloink") -> drawGloinkQueen(canvas, w, h, paint)
            key.contains("loolilalu") || key.contains("princess_candy") -> drawCandyPrincess(canvas, w, h, paint)
            else -> drawPomni(canvas, w, h, paint, key)
        }
    }

    /** Jester girl — big eyes, pointed hat. */
    private fun drawPomni(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        val step = stepOf(key)
        val cx = w / 2f
        if (include(step, 1)) {
            canvas.drawCircle(cx, h * 0.42f, w * 0.16f, paint)
        }
        if (include(step, 2)) {
            val hat = Path().apply {
                moveTo(cx - w * 0.12f, h * 0.32f)
                lineTo(cx - w * 0.22f, h * 0.12f)
                lineTo(cx - w * 0.02f, h * 0.28f)
                lineTo(cx + w * 0.02f, h * 0.28f)
                lineTo(cx + w * 0.22f, h * 0.12f)
                lineTo(cx + w * 0.12f, h * 0.32f)
            }
            canvas.drawPath(hat, paint)
            canvas.drawCircle(cx - w * 0.22f, h * 0.12f, 10f, paint)
            canvas.drawCircle(cx + w * 0.22f, h * 0.12f, 10f, paint)
        }
        if (include(step, 3)) {
            canvas.drawOval(RectF(cx - w * 0.1f, h * 0.36f, cx - w * 0.02f, h * 0.48f), paint)
            canvas.drawOval(RectF(cx + w * 0.02f, h * 0.36f, cx + w * 0.1f, h * 0.48f), paint)
            canvas.drawCircle(cx - w * 0.06f, h * 0.42f, 5f, paint)
            canvas.drawCircle(cx + w * 0.06f, h * 0.42f, 5f, paint)
            canvas.drawArc(RectF(cx - w * 0.05f, h * 0.46f, cx + w * 0.05f, h * 0.54f), 20f, 140f, false, paint)
        }
        if (include(step, 4)) {
            canvas.drawRect(cx - w * 0.1f, h * 0.58f, cx + w * 0.1f, h * 0.78f, paint)
            canvas.drawLine(cx - w * 0.1f, h * 0.62f, cx - w * 0.2f, h * 0.72f, paint)
            canvas.drawLine(cx + w * 0.1f, h * 0.62f, cx + w * 0.2f, h * 0.72f, paint)
            canvas.drawLine(cx - w * 0.04f, h * 0.78f, cx - w * 0.06f, h * 0.9f, paint)
            canvas.drawLine(cx + w * 0.04f, h * 0.78f, cx + w * 0.06f, h * 0.9f, paint)
            // ruffle collar
            canvas.drawOval(RectF(cx - w * 0.14f, h * 0.54f, cx + w * 0.14f, h * 0.62f), paint)
        }
    }

    private fun drawJax(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        // tall rabbit head
        canvas.drawOval(RectF(cx - w * 0.14f, h * 0.28f, cx + w * 0.14f, h * 0.55f), paint)
        canvas.drawOval(RectF(cx - w * 0.16f, h * 0.08f, cx - w * 0.06f, h * 0.32f), paint)
        canvas.drawOval(RectF(cx + w * 0.06f, h * 0.08f, cx + w * 0.16f, h * 0.32f), paint)
        canvas.drawCircle(cx - w * 0.05f, h * 0.38f, 8f, paint)
        canvas.drawCircle(cx + w * 0.05f, h * 0.38f, 8f, paint)
        canvas.drawArc(RectF(cx - w * 0.08f, h * 0.42f, cx + w * 0.08f, h * 0.52f), 10f, 160f, false, paint)
        canvas.drawRect(cx - w * 0.1f, h * 0.55f, cx + w * 0.1f, h * 0.82f, paint)
        canvas.drawLine(cx - w * 0.1f, h * 0.6f, cx - w * 0.2f, h * 0.75f, paint)
        canvas.drawLine(cx + w * 0.1f, h * 0.6f, cx + w * 0.2f, h * 0.75f, paint)
        canvas.drawLine(cx - w * 0.04f, h * 0.82f, cx - w * 0.05f, h * 0.92f, paint)
        canvas.drawLine(cx + w * 0.04f, h * 0.82f, cx + w * 0.05f, h * 0.92f, paint)
    }

    private fun drawRagatha(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawCircle(cx, h * 0.32f, w * 0.14f, paint)
        // yarn curls
        for (i in -2..2) {
            canvas.drawCircle(cx + i * w * 0.05f, h * 0.2f, 12f, paint)
        }
        canvas.drawCircle(cx - w * 0.05f, h * 0.3f, 10f, paint)
        canvas.drawCircle(cx + w * 0.05f, h * 0.3f, 10f, paint)
        canvas.drawLine(cx - w * 0.02f, h * 0.3f, cx + w * 0.02f, h * 0.3f, paint) // button stitch
        canvas.drawArc(RectF(cx - w * 0.06f, h * 0.34f, cx + w * 0.06f, h * 0.42f), 20f, 140f, false, paint)
        // dress
        val dress = Path().apply {
            moveTo(cx - w * 0.08f, h * 0.46f)
            lineTo(cx + w * 0.08f, h * 0.46f)
            lineTo(cx + w * 0.18f, h * 0.82f)
            lineTo(cx - w * 0.18f, h * 0.82f)
            close()
        }
        canvas.drawPath(dress, paint)
        canvas.drawLine(cx - w * 0.08f, h * 0.5f, cx - w * 0.18f, h * 0.62f, paint)
        canvas.drawLine(cx + w * 0.08f, h * 0.5f, cx + w * 0.18f, h * 0.62f, paint)
    }

    private fun drawCaine(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        // denture head
        canvas.drawOval(RectF(cx - w * 0.22f, h * 0.28f, cx + w * 0.22f, h * 0.55f), paint)
        // teeth row
        for (i in 0..5) {
            val x = cx - w * 0.15f + i * w * 0.05f
            canvas.drawRect(x, h * 0.38f, x + w * 0.035f, h * 0.48f, paint)
        }
        canvas.drawCircle(cx - w * 0.08f, h * 0.34f, 10f, paint)
        canvas.drawCircle(cx + w * 0.08f, h * 0.34f, 10f, paint)
        // top hat
        canvas.drawRect(cx - w * 0.1f, h * 0.12f, cx + w * 0.1f, h * 0.28f, paint)
        canvas.drawRect(cx - w * 0.16f, h * 0.26f, cx + w * 0.16f, h * 0.3f, paint)
        // arms
        canvas.drawLine(cx - w * 0.22f, h * 0.45f, cx - w * 0.35f, h * 0.6f, paint)
        canvas.drawLine(cx + w * 0.22f, h * 0.45f, cx + w * 0.35f, h * 0.6f, paint)
        canvas.drawOval(RectF(cx - w * 0.12f, h * 0.55f, cx + w * 0.12f, h * 0.85f), paint)
    }

    private fun drawKinger(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        // chess king piece head
        canvas.drawCircle(cx, h * 0.38f, w * 0.14f, paint)
        canvas.drawRect(cx - w * 0.04f, h * 0.12f, cx + w * 0.04f, h * 0.26f, paint)
        canvas.drawRect(cx - w * 0.08f, h * 0.18f, cx + w * 0.08f, h * 0.24f, paint)
        canvas.drawCircle(cx - w * 0.05f, h * 0.36f, 7f, paint)
        canvas.drawCircle(cx + w * 0.05f, h * 0.36f, 7f, paint)
        canvas.drawRect(cx - w * 0.12f, h * 0.52f, cx + w * 0.12f, h * 0.78f, paint)
        canvas.drawOval(RectF(cx - w * 0.16f, h * 0.48f, cx + w * 0.16f, h * 0.58f), paint)
        canvas.drawLine(w * 0.2f, h * 0.85f, w * 0.8f, h * 0.85f, paint)
    }

    private fun drawGangle(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        // ribbon body + comedy/tragedy masks
        canvas.drawCircle(cx - w * 0.12f, h * 0.35f, w * 0.1f, paint)
        canvas.drawCircle(cx + w * 0.12f, h * 0.35f, w * 0.1f, paint)
        canvas.drawArc(RectF(cx - w * 0.18f, h * 0.32f, cx - w * 0.06f, h * 0.42f), 20f, 140f, false, paint)
        canvas.drawArc(RectF(cx + w * 0.06f, h * 0.3f, cx + w * 0.18f, h * 0.4f), 200f, 140f, false, paint)
        canvas.drawCircle(cx - w * 0.15f, h * 0.32f, 4f, paint)
        canvas.drawCircle(cx - w * 0.09f, h * 0.32f, 4f, paint)
        canvas.drawCircle(cx + w * 0.09f, h * 0.32f, 4f, paint)
        canvas.drawCircle(cx + w * 0.15f, h * 0.32f, 4f, paint)
        // ribbon loops
        canvas.drawOval(RectF(cx - w * 0.08f, h * 0.48f, cx + w * 0.08f, h * 0.7f), paint)
        canvas.drawOval(RectF(cx - w * 0.18f, h * 0.55f, cx - w * 0.02f, h * 0.85f), paint)
        canvas.drawOval(RectF(cx + w * 0.02f, h * 0.55f, cx + w * 0.18f, h * 0.85f), paint)
    }

    private fun drawZooble(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        // abstract toy parts
        canvas.drawRect(cx - w * 0.08f, h * 0.3f, cx + w * 0.08f, h * 0.48f, paint)
        canvas.drawCircle(cx - w * 0.18f, h * 0.38f, w * 0.08f, paint)
        canvas.drawCircle(cx + w * 0.18f, h * 0.38f, w * 0.08f, paint)
        canvas.drawOval(RectF(cx - w * 0.12f, h * 0.48f, cx + w * 0.12f, h * 0.72f), paint)
        canvas.drawLine(cx - w * 0.06f, h * 0.72f, cx - w * 0.1f, h * 0.88f, paint)
        canvas.drawLine(cx + w * 0.06f, h * 0.72f, cx + w * 0.14f, h * 0.86f, paint)
        canvas.drawCircle(cx - w * 0.04f, h * 0.36f, 6f, paint)
        canvas.drawCircle(cx + w * 0.04f, h * 0.36f, 6f, paint)
        // antenna
        canvas.drawLine(cx, h * 0.3f, cx, h * 0.18f, paint)
        canvas.drawCircle(cx, h * 0.16f, 8f, paint)
    }

    /** 瑞比特 — 杰克斯的青蛙朋友（后抽象化） */
    private fun drawRibbit(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawOval(RectF(cx - w * 0.18f, h * 0.28f, cx + w * 0.18f, h * 0.55f), paint)
        // big eye bumps
        canvas.drawCircle(cx - w * 0.1f, h * 0.28f, w * 0.07f, paint)
        canvas.drawCircle(cx + w * 0.1f, h * 0.28f, w * 0.07f, paint)
        canvas.drawCircle(cx - w * 0.1f, h * 0.28f, w * 0.03f, paint)
        canvas.drawCircle(cx + w * 0.1f, h * 0.28f, w * 0.03f, paint)
        // smile
        canvas.drawArc(RectF(cx - w * 0.1f, h * 0.38f, cx + w * 0.1f, h * 0.5f), 20f, 140f, false, paint)
        // body
        canvas.drawOval(RectF(cx - w * 0.14f, h * 0.52f, cx + w * 0.14f, h * 0.78f), paint)
        // frog legs
        canvas.drawLine(cx - w * 0.14f, h * 0.65f, cx - w * 0.28f, h * 0.8f, paint)
        canvas.drawLine(cx + w * 0.14f, h * 0.65f, cx + w * 0.28f, h * 0.8f, paint)
        canvas.drawLine(cx - w * 0.28f, h * 0.8f, cx - w * 0.22f, h * 0.85f, paint)
        canvas.drawLine(cx + w * 0.28f, h * 0.8f, cx + w * 0.22f, h * 0.85f, paint)
        canvas.drawLine(cx - w * 0.06f, h * 0.78f, cx - w * 0.1f, h * 0.9f, paint)
        canvas.drawLine(cx + w * 0.06f, h * 0.78f, cx + w * 0.1f, h * 0.9f, paint)
    }

    /** 卡夫莫 — 黄衣小丑（试播集抽象化） */
    private fun drawKaufmo(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawCircle(cx, h * 0.32f, w * 0.14f, paint)
        // clown hair tufts
        canvas.drawCircle(cx - w * 0.14f, h * 0.22f, 14f, paint)
        canvas.drawCircle(cx + w * 0.14f, h * 0.22f, 14f, paint)
        canvas.drawCircle(cx - w * 0.05f, h * 0.3f, 8f, paint)
        canvas.drawCircle(cx + w * 0.05f, h * 0.3f, 8f, paint)
        canvas.drawOval(RectF(cx - w * 0.04f, h * 0.34f, cx + w * 0.04f, h * 0.4f), paint)
        canvas.drawArc(RectF(cx - w * 0.08f, h * 0.36f, cx + w * 0.08f, h * 0.46f), 20f, 140f, false, paint)
        // ruffle + body
        canvas.drawOval(RectF(cx - w * 0.16f, h * 0.44f, cx + w * 0.16f, h * 0.56f), paint)
        canvas.drawRect(cx - w * 0.12f, h * 0.54f, cx + w * 0.12f, h * 0.78f, paint)
        canvas.drawLine(cx - w * 0.12f, h * 0.6f, cx - w * 0.22f, h * 0.72f, paint)
        canvas.drawLine(cx + w * 0.12f, h * 0.6f, cx + w * 0.22f, h * 0.72f, paint)
        canvas.drawLine(cx - w * 0.05f, h * 0.78f, cx - w * 0.06f, h * 0.9f, paint)
        canvas.drawLine(cx + w * 0.05f, h * 0.78f, cx + w * 0.06f, h * 0.9f, paint)
        // joke book hint
        canvas.drawRect(cx + w * 0.18f, h * 0.62f, cx + w * 0.3f, h * 0.74f, paint)
    }

    /** 泡泡 — 凯恩的助手 */
    private fun drawBubble(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        val cy = h * 0.45f
        canvas.drawCircle(cx, cy, w * 0.22f, paint)
        // sharp grin
        canvas.drawArc(RectF(cx - w * 0.14f, cy - w * 0.02f, cx + w * 0.14f, cy + w * 0.16f), 10f, 160f, false, paint)
        for (i in 0..4) {
            val x = cx - w * 0.1f + i * w * 0.05f
            canvas.drawLine(x, cy + w * 0.02f, x + w * 0.015f, cy + w * 0.1f, paint)
        }
        canvas.drawCircle(cx - w * 0.08f, cy - w * 0.06f, 8f, paint)
        canvas.drawCircle(cx + w * 0.08f, cy - w * 0.06f, 8f, paint)
        // highlight
        canvas.drawCircle(cx - w * 0.1f, cy - w * 0.12f, 10f, paint)
    }

    /** 奎妮 — 金戈的妻子（皇后棋，后抽象化） */
    private fun drawQueenie(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawCircle(cx, h * 0.35f, w * 0.13f, paint)
        // queen coronet balls
        canvas.drawCircle(cx - w * 0.1f, h * 0.22f, 10f, paint)
        canvas.drawCircle(cx, h * 0.18f, 12f, paint)
        canvas.drawCircle(cx + w * 0.1f, h * 0.22f, 10f, paint)
        canvas.drawCircle(cx - w * 0.05f, h * 0.33f, 6f, paint)
        canvas.drawCircle(cx + w * 0.05f, h * 0.33f, 6f, paint)
        canvas.drawRect(cx - w * 0.12f, h * 0.48f, cx + w * 0.12f, h * 0.78f, paint)
        canvas.drawOval(RectF(cx - w * 0.16f, h * 0.45f, cx + w * 0.16f, h * 0.55f), paint)
        canvas.drawLine(w * 0.25f, h * 0.85f, w * 0.75f, h * 0.85f, paint)
        // tiny insect accent
        canvas.drawCircle(cx + w * 0.2f, h * 0.55f, 8f, paint)
        canvas.drawLine(cx + w * 0.2f, h * 0.55f, cx + w * 0.26f, h * 0.5f, paint)
    }

    /** 斯夸奇 — 黄狗，最早抽象化者之一 */
    private fun drawScratch(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawOval(RectF(cx - w * 0.16f, h * 0.28f, cx + w * 0.16f, h * 0.52f), paint)
        canvas.drawCircle(cx - w * 0.14f, h * 0.22f, w * 0.06f, paint)
        canvas.drawCircle(cx + w * 0.14f, h * 0.22f, w * 0.06f, paint)
        canvas.drawCircle(cx - w * 0.06f, h * 0.38f, 7f, paint)
        canvas.drawCircle(cx + w * 0.06f, h * 0.38f, 7f, paint)
        canvas.drawOval(RectF(cx - w * 0.04f, h * 0.42f, cx + w * 0.04f, h * 0.48f), paint)
        canvas.drawOval(RectF(cx - w * 0.14f, h * 0.5f, cx + w * 0.14f, h * 0.75f), paint)
        canvas.drawLine(cx - w * 0.14f, h * 0.58f, cx - w * 0.24f, h * 0.7f, paint)
        canvas.drawLine(cx + w * 0.14f, h * 0.58f, cx + w * 0.24f, h * 0.7f, paint)
        canvas.drawLine(cx - w * 0.06f, h * 0.75f, cx - w * 0.08f, h * 0.9f, paint)
        canvas.drawLine(cx + w * 0.06f, h * 0.75f, cx + w * 0.08f, h * 0.9f, paint)
        // tail
        canvas.drawArc(RectF(cx + w * 0.1f, h * 0.55f, cx + w * 0.28f, h * 0.75f), -20f, 120f, false, paint)
    }

    /** 哥米果 — 糖果谷鳄鱼 */
    private fun drawGummigoo(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawOval(RectF(cx - w * 0.2f, h * 0.32f, cx + w * 0.22f, h * 0.58f), paint)
        canvas.drawOval(RectF(cx + w * 0.08f, h * 0.28f, cx + w * 0.28f, h * 0.48f), paint)
        canvas.drawCircle(cx + w * 0.16f, h * 0.36f, 7f, paint)
        canvas.drawCircle(cx + w * 0.22f, h * 0.36f, 7f, paint)
        // snout teeth
        canvas.drawLine(cx + w * 0.22f, h * 0.42f, cx + w * 0.32f, h * 0.44f, paint)
        for (i in 0..3) {
            val x = cx + w * 0.18f + i * w * 0.03f
            canvas.drawLine(x, h * 0.44f, x, h * 0.48f, paint)
        }
        canvas.drawLine(cx - w * 0.1f, h * 0.55f, cx - w * 0.18f, h * 0.75f, paint)
        canvas.drawLine(cx + w * 0.05f, h * 0.58f, cx + w * 0.08f, h * 0.78f, paint)
        canvas.drawLine(cx - w * 0.05f, h * 0.58f, cx - w * 0.02f, h * 0.8f, paint)
        canvas.drawLine(cx + w * 0.12f, h * 0.55f, cx + w * 0.2f, h * 0.72f, paint)
        // cowboy hat
        canvas.drawRect(cx - w * 0.08f, h * 0.2f, cx + w * 0.12f, h * 0.3f, paint)
        canvas.drawRect(cx - w * 0.14f, h * 0.28f, cx + w * 0.18f, h * 0.32f, paint)
    }

    /** 球人 — 蓝色球体拼接人 */
    private fun drawOrbsman(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawCircle(cx, h * 0.22f, w * 0.08f, paint)
        canvas.drawCircle(cx, h * 0.38f, w * 0.1f, paint)
        canvas.drawCircle(cx - w * 0.14f, h * 0.4f, w * 0.07f, paint)
        canvas.drawCircle(cx + w * 0.14f, h * 0.4f, w * 0.07f, paint)
        canvas.drawCircle(cx - w * 0.06f, h * 0.55f, w * 0.08f, paint)
        canvas.drawCircle(cx + w * 0.06f, h * 0.55f, w * 0.08f, paint)
        canvas.drawCircle(cx - w * 0.1f, h * 0.72f, w * 0.07f, paint)
        canvas.drawCircle(cx + w * 0.1f, h * 0.72f, w * 0.07f, paint)
        canvas.drawCircle(cx - w * 0.04f, h * 0.2f, 4f, paint)
        canvas.drawCircle(cx + w * 0.04f, h * 0.2f, 4f, paint)
    }

    /** 抽象化形态 — 多眼黑色几何体 */
    private fun drawAbstracted(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        val blob = Path().apply {
            moveTo(cx, h * 0.15f)
            cubicTo(w * 0.85f, h * 0.2f, w * 0.9f, h * 0.55f, cx + w * 0.15f, h * 0.75f)
            cubicTo(cx, h * 0.9f, w * 0.2f, h * 0.85f, w * 0.15f, h * 0.5f)
            cubicTo(w * 0.1f, h * 0.25f, cx - w * 0.2f, h * 0.12f, cx, h * 0.15f)
            close()
        }
        canvas.drawPath(blob, paint)
        val eyes = listOf(
            cx - w * 0.12f to h * 0.32f,
            cx + w * 0.1f to h * 0.28f,
            cx to h * 0.42f,
            cx - w * 0.08f to h * 0.55f,
            cx + w * 0.14f to h * 0.5f,
            cx + w * 0.02f to h * 0.62f,
            cx - w * 0.16f to h * 0.45f
        )
        eyes.forEach { (x, y) ->
            canvas.drawOval(RectF(x - 14f, y - 10f, x + 14f, y + 10f), paint)
            canvas.drawCircle(x, y, 4f, paint)
        }
    }

    private fun drawGloinkQueen(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        // big geometric bug queen
        canvas.drawOval(RectF(cx - w * 0.22f, h * 0.35f, cx + w * 0.22f, h * 0.7f), paint)
        canvas.drawCircle(cx, h * 0.28f, w * 0.12f, paint)
        canvas.drawCircle(cx - w * 0.05f, h * 0.26f, 6f, paint)
        canvas.drawCircle(cx + w * 0.05f, h * 0.26f, 6f, paint)
        for (i in 0 until 3) {
            val y = h * (0.42f + i * 0.08f)
            canvas.drawLine(cx - w * 0.22f, y, cx - w * 0.34f, y + h * 0.04f, paint)
            canvas.drawLine(cx + w * 0.22f, y, cx + w * 0.34f, y + h * 0.04f, paint)
        }
        canvas.drawLine(cx - w * 0.08f, h * 0.7f, cx - w * 0.12f, h * 0.88f, paint)
        canvas.drawLine(cx + w * 0.08f, h * 0.7f, cx + w * 0.12f, h * 0.88f, paint)
        // crown spike
        canvas.drawLine(cx, h * 0.16f, cx, h * 0.28f, paint)
        canvas.drawCircle(cx, h * 0.14f, 8f, paint)
    }

    private fun drawCandyPrincess(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawCircle(cx, h * 0.28f, w * 0.1f, paint)
        // lollipop hair swirl
        canvas.drawCircle(cx + w * 0.12f, h * 0.18f, w * 0.08f, paint)
        canvas.drawArc(RectF(cx + w * 0.04f, h * 0.1f, cx + w * 0.2f, h * 0.26f), 0f, 300f, false, paint)
        canvas.drawCircle(cx - w * 0.04f, h * 0.26f, 5f, paint)
        canvas.drawCircle(cx + w * 0.04f, h * 0.26f, 5f, paint)
        val dress = Path().apply {
            moveTo(cx - w * 0.08f, h * 0.4f)
            lineTo(cx + w * 0.08f, h * 0.4f)
            lineTo(cx + w * 0.2f, h * 0.85f)
            lineTo(cx - w * 0.2f, h * 0.85f)
            close()
        }
        canvas.drawPath(dress, paint)
        canvas.drawLine(cx - w * 0.08f, h * 0.48f, cx - w * 0.18f, h * 0.6f, paint)
        canvas.drawLine(cx + w * 0.08f, h * 0.48f, cx + w * 0.18f, h * 0.6f, paint)
    }

    private fun drawDelta(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        when {
            key.contains("operator") -> drawDeltaOperator(canvas, w, h, paint, key)
            key.contains("sniper") -> drawSniperRifle(canvas, w, h, paint)
            key.contains("shotgun") -> drawShotgun(canvas, w, h, paint)
            key.contains("pistol") -> drawPistol(canvas, w, h, paint)
            key.contains("helmet") -> drawTacticalHelmet(canvas, w, h, paint)
            key.contains("rifle") || key.contains("delta_ar") -> drawAssaultRifle(canvas, w, h, paint)
            else -> drawDeltaOperator(canvas, w, h, paint, key)
        }
    }

    private fun drawDeltaOperator(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        val step = stepOf(key)
        val cx = w / 2f
        if (include(step, 1)) {
            canvas.drawCircle(cx, h * 0.22f, w * 0.08f, paint)
            canvas.drawRect(cx - w * 0.1f, h * 0.18f, cx + w * 0.1f, h * 0.26f, paint) // helmet brim
        }
        if (include(step, 2)) {
            canvas.drawRect(cx - w * 0.12f, h * 0.3f, cx + w * 0.12f, h * 0.55f, paint)
            // vest lines
            canvas.drawLine(cx - w * 0.12f, h * 0.38f, cx + w * 0.12f, h * 0.38f, paint)
            canvas.drawLine(cx - w * 0.12f, h * 0.46f, cx + w * 0.12f, h * 0.46f, paint)
        }
        if (include(step, 3)) {
            canvas.drawLine(cx - w * 0.12f, h * 0.35f, cx - w * 0.22f, h * 0.5f, paint)
            canvas.drawLine(cx + w * 0.12f, h * 0.35f, cx + w * 0.28f, h * 0.42f, paint)
            // rifle held
            canvas.drawRect(cx + w * 0.08f, h * 0.4f, cx + w * 0.42f, h * 0.45f, paint)
            canvas.drawRect(cx + w * 0.3f, h * 0.36f, cx + w * 0.34f, h * 0.4f, paint)
        }
        if (include(step, 4)) {
            canvas.drawLine(cx - w * 0.06f, h * 0.55f, cx - w * 0.08f, h * 0.85f, paint)
            canvas.drawLine(cx + w * 0.06f, h * 0.55f, cx + w * 0.08f, h * 0.85f, paint)
            canvas.drawLine(cx - w * 0.08f, h * 0.85f, cx - w * 0.14f, h * 0.88f, paint)
            canvas.drawLine(cx + w * 0.08f, h * 0.85f, cx + w * 0.14f, h * 0.88f, paint)
        }
    }

    private fun drawAssaultRifle(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        // side view AR
        canvas.drawRect(w * 0.18f, h * 0.42f, w * 0.72f, h * 0.52f, paint)
        canvas.drawRect(w * 0.72f, h * 0.44f, w * 0.88f, h * 0.5f, paint) // barrel
        canvas.drawRect(w * 0.12f, h * 0.4f, w * 0.22f, h * 0.55f, paint) // stock
        canvas.drawRect(w * 0.4f, h * 0.52f, w * 0.48f, h * 0.62f, paint) // mag
        canvas.drawRect(w * 0.5f, h * 0.38f, w * 0.58f, h * 0.42f, paint) // sight
        canvas.drawLine(w * 0.55f, h * 0.52f, w * 0.55f, h * 0.58f, paint)
        canvas.drawRect(w * 0.52f, h * 0.52f, w * 0.62f, h * 0.56f, paint) // grip
    }

    private fun drawSniperRifle(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        canvas.drawRect(w * 0.1f, h * 0.44f, w * 0.78f, h * 0.52f, paint)
        canvas.drawRect(w * 0.78f, h * 0.46f, w * 0.92f, h * 0.5f, paint)
        canvas.drawRect(w * 0.05f, h * 0.4f, w * 0.16f, h * 0.56f, paint)
        canvas.drawRect(w * 0.35f, h * 0.52f, w * 0.42f, h * 0.68f, paint)
        // scope
        canvas.drawRect(w * 0.4f, h * 0.34f, w * 0.58f, h * 0.44f, paint)
        canvas.drawCircle(w * 0.42f, h * 0.39f, 6f, paint)
        canvas.drawCircle(w * 0.56f, h * 0.39f, 6f, paint)
        canvas.drawLine(w * 0.55f, h * 0.52f, w * 0.7f, h * 0.7f, paint) // bipod hint
    }

    private fun drawPistol(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        canvas.drawRect(w * 0.3f, h * 0.38f, w * 0.7f, h * 0.5f, paint)
        canvas.drawRect(w * 0.7f, h * 0.4f, w * 0.82f, h * 0.48f, paint)
        canvas.drawRect(w * 0.38f, h * 0.5f, w * 0.52f, h * 0.72f, paint)
        canvas.drawRect(w * 0.48f, h * 0.5f, w * 0.58f, h * 0.58f, paint)
        canvas.drawLine(w * 0.55f, h * 0.5f, w * 0.55f, h * 0.56f, paint)
    }

    private fun drawShotgun(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        canvas.drawRect(w * 0.12f, h * 0.44f, w * 0.7f, h * 0.54f, paint)
        canvas.drawRect(w * 0.7f, h * 0.46f, w * 0.9f, h * 0.52f, paint)
        canvas.drawRect(w * 0.08f, h * 0.4f, w * 0.2f, h * 0.6f, paint)
        canvas.drawRect(w * 0.45f, h * 0.54f, w * 0.55f, h * 0.68f, paint)
        canvas.drawOval(RectF(w * 0.86f, h * 0.44f, w * 0.94f, h * 0.54f), paint)
    }

    private fun drawTacticalHelmet(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawOval(RectF(cx - w * 0.22f, h * 0.28f, cx + w * 0.22f, h * 0.62f), paint)
        canvas.drawRect(cx - w * 0.24f, h * 0.48f, cx + w * 0.24f, h * 0.58f, paint)
        canvas.drawRect(cx - w * 0.18f, h * 0.4f, cx + w * 0.18f, h * 0.5f, paint) // visor
        canvas.drawLine(cx - w * 0.1f, h * 0.32f, cx + w * 0.1f, h * 0.32f, paint)
        canvas.drawCircle(cx + w * 0.16f, h * 0.36f, 8f, paint) // cam mount
        canvas.drawRect(cx - w * 0.06f, h * 0.58f, cx + w * 0.06f, h * 0.7f, paint)
    }

    private fun drawMarvel(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        when {
            key.contains("spider") -> drawSpiderHero(canvas, w, h, paint, key)
            key.contains("cap") -> drawCapHero(canvas, w, h, paint)
            key.contains("iron") -> drawIronHelmet(canvas, w, h, paint)
            key.contains("thor") -> drawThor(canvas, w, h, paint)
            key.contains("hulk") -> drawHulk(canvas, w, h, paint)
            key.contains("panther") -> drawPantherMask(canvas, w, h, paint)
            key.contains("shield") -> drawVibraniumShield(canvas, w, h, paint)
            else -> drawSpiderHero(canvas, w, h, paint, key)
        }
    }

    private fun drawSpiderHero(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        val step = stepOf(key)
        val cx = w / 2f
        if (include(step, 1)) {
            canvas.drawOval(RectF(cx - w * 0.12f, h * 0.12f, cx + w * 0.12f, h * 0.32f), paint)
        }
        if (include(step, 2)) {
            canvas.drawOval(RectF(cx - w * 0.14f, h * 0.32f, cx + w * 0.14f, h * 0.62f), paint)
            // spider emblem
            canvas.drawCircle(cx, h * 0.42f, w * 0.04f, paint)
            for (i in 0 until 4) {
                val a = Math.toRadians((-60 + i * 40).toDouble())
                canvas.drawLine(
                    cx, h * 0.42f,
                    cx + (cos(a) * w * 0.08).toFloat(),
                    h * 0.42f + (sin(a) * w * 0.06).toFloat(),
                    paint
                )
            }
        }
        if (include(step, 3)) {
            // eye lenses
            canvas.drawOval(RectF(cx - w * 0.1f, h * 0.18f, cx - w * 0.02f, h * 0.26f), paint)
            canvas.drawOval(RectF(cx + w * 0.02f, h * 0.18f, cx + w * 0.1f, h * 0.26f), paint)
            canvas.drawLine(cx - w * 0.14f, h * 0.4f, cx - w * 0.28f, h * 0.28f, paint)
            canvas.drawLine(cx + w * 0.14f, h * 0.4f, cx + w * 0.28f, h * 0.28f, paint)
        }
        if (include(step, 4)) {
            canvas.drawLine(cx - w * 0.06f, h * 0.62f, cx - w * 0.1f, h * 0.88f, paint)
            canvas.drawLine(cx + w * 0.06f, h * 0.62f, cx + w * 0.1f, h * 0.88f, paint)
            // web swirl hint
            canvas.drawArc(RectF(cx - w * 0.3f, h * 0.2f, cx - w * 0.1f, h * 0.4f), 200f, 100f, false, paint)
        }
    }

    private fun drawCapHero(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawCircle(cx, h * 0.22f, w * 0.09f, paint)
        canvas.drawRect(cx - w * 0.11f, h * 0.31f, cx + w * 0.11f, h * 0.58f, paint)
        canvas.drawLine(cx - w * 0.11f, h * 0.38f, cx - w * 0.22f, h * 0.5f, paint)
        canvas.drawLine(cx + w * 0.11f, h * 0.38f, cx + w * 0.2f, h * 0.48f, paint)
        canvas.drawLine(cx - w * 0.05f, h * 0.58f, cx - w * 0.06f, h * 0.85f, paint)
        canvas.drawLine(cx + w * 0.05f, h * 0.58f, cx + w * 0.06f, h * 0.85f, paint)
        // shield
        canvas.drawCircle(cx + w * 0.22f, h * 0.48f, w * 0.12f, paint)
        canvas.drawCircle(cx + w * 0.22f, h * 0.48f, w * 0.07f, paint)
        canvas.drawCircle(cx + w * 0.22f, h * 0.48f, w * 0.03f, paint)
        // star in shield
        val star = starPath(cx + w * 0.22f, h * 0.48f, w * 0.025f, w * 0.01f)
        canvas.drawPath(star, paint)
    }

    private fun drawVibraniumShield(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        val cy = h / 2f
        canvas.drawCircle(cx, cy, min(w, h) * 0.35f, paint)
        canvas.drawCircle(cx, cy, min(w, h) * 0.25f, paint)
        canvas.drawCircle(cx, cy, min(w, h) * 0.12f, paint)
        canvas.drawPath(starPath(cx, cy, min(w, h) * 0.08f, min(w, h) * 0.035f), paint)
    }

    private fun drawIronHelmet(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawOval(RectF(cx - w * 0.22f, h * 0.2f, cx + w * 0.22f, h * 0.75f), paint)
        // faceplate
        canvas.drawRect(cx - w * 0.14f, h * 0.38f, cx + w * 0.14f, h * 0.58f, paint)
        canvas.drawRect(cx - w * 0.12f, h * 0.42f, cx - w * 0.02f, h * 0.48f, paint)
        canvas.drawRect(cx + w * 0.02f, h * 0.42f, cx + w * 0.12f, h * 0.48f, paint)
        canvas.drawRect(cx - w * 0.04f, h * 0.52f, cx + w * 0.04f, h * 0.56f, paint)
        // cheek vents
        canvas.drawLine(cx - w * 0.2f, h * 0.5f, cx - w * 0.14f, h * 0.55f, paint)
        canvas.drawLine(cx + w * 0.2f, h * 0.5f, cx + w * 0.14f, h * 0.55f, paint)
        canvas.drawLine(cx - w * 0.08f, h * 0.22f, cx + w * 0.08f, h * 0.22f, paint)
    }

    private fun drawThor(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawCircle(cx - w * 0.08f, h * 0.22f, w * 0.09f, paint)
        // flowing hair
        canvas.drawOval(RectF(cx - w * 0.2f, h * 0.12f, cx + w * 0.02f, h * 0.35f), paint)
        canvas.drawRect(cx - w * 0.16f, h * 0.32f, cx, h * 0.58f, paint)
        canvas.drawLine(cx - w * 0.16f, h * 0.4f, cx - w * 0.28f, h * 0.5f, paint)
        canvas.drawLine(cx, h * 0.4f, cx + w * 0.12f, h * 0.48f, paint)
        canvas.drawLine(cx - w * 0.1f, h * 0.58f, cx - w * 0.12f, h * 0.85f, paint)
        canvas.drawLine(cx - w * 0.04f, h * 0.58f, cx - w * 0.02f, h * 0.85f, paint)
        // hammer
        canvas.drawRect(cx + w * 0.18f, h * 0.35f, cx + w * 0.38f, h * 0.5f, paint)
        canvas.drawRect(cx + w * 0.26f, h * 0.5f, cx + w * 0.3f, h * 0.75f, paint)
        canvas.drawRect(cx + w * 0.22f, h * 0.72f, cx + w * 0.34f, h * 0.78f, paint)
    }

    private fun drawHulk(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawCircle(cx, h * 0.2f, w * 0.1f, paint)
        // bulky torso
        canvas.drawRect(cx - w * 0.2f, h * 0.3f, cx + w * 0.2f, h * 0.58f, paint)
        canvas.drawOval(RectF(cx - w * 0.28f, h * 0.32f, cx - w * 0.12f, h * 0.55f), paint)
        canvas.drawOval(RectF(cx + w * 0.12f, h * 0.32f, cx + w * 0.28f, h * 0.55f), paint)
        canvas.drawLine(cx - w * 0.1f, h * 0.58f, cx - w * 0.14f, h * 0.88f, paint)
        canvas.drawLine(cx + w * 0.1f, h * 0.58f, cx + w * 0.14f, h * 0.88f, paint)
        canvas.drawArc(RectF(cx - w * 0.06f, h * 0.2f, cx + w * 0.06f, h * 0.28f), 20f, 140f, false, paint)
        canvas.drawCircle(cx - w * 0.04f, h * 0.18f, 5f, paint)
        canvas.drawCircle(cx + w * 0.04f, h * 0.18f, 5f, paint)
    }

    private fun drawPantherMask(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawOval(RectF(cx - w * 0.22f, h * 0.22f, cx + w * 0.22f, h * 0.72f), paint)
        // ears
        val left = Path().apply {
            moveTo(cx - w * 0.18f, h * 0.28f)
            lineTo(cx - w * 0.28f, h * 0.12f)
            lineTo(cx - w * 0.08f, h * 0.24f)
        }
        val right = Path().apply {
            moveTo(cx + w * 0.18f, h * 0.28f)
            lineTo(cx + w * 0.28f, h * 0.12f)
            lineTo(cx + w * 0.08f, h * 0.24f)
        }
        canvas.drawPath(left, paint)
        canvas.drawPath(right, paint)
        canvas.drawOval(RectF(cx - w * 0.14f, h * 0.38f, cx - w * 0.04f, h * 0.48f), paint)
        canvas.drawOval(RectF(cx + w * 0.04f, h * 0.38f, cx + w * 0.14f, h * 0.48f), paint)
        canvas.drawLine(cx, h * 0.48f, cx, h * 0.58f, paint)
        canvas.drawArc(RectF(cx - w * 0.08f, h * 0.55f, cx + w * 0.08f, h * 0.65f), 20f, 140f, false, paint)
        // necklace hint
        canvas.drawArc(RectF(cx - w * 0.2f, h * 0.65f, cx + w * 0.2f, h * 0.85f), 200f, 140f, false, paint)
    }

    private fun drawDisney(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        when {
            key.contains("mickey") -> drawMickey(canvas, w, h, paint, key)
            key.contains("elsa") -> drawElsa(canvas, w, h, paint)
            key.contains("stitch") -> drawStitch(canvas, w, h, paint)
            key.contains("baymax") -> drawBaymax(canvas, w, h, paint)
            key.contains("princess") -> drawPrincess(canvas, w, h, paint)
            key.contains("donald") -> drawDonald(canvas, w, h, paint)
            key.contains("pooh") -> drawPooh(canvas, w, h, paint)
            key.contains("frozen_olaf") || key.contains("olaf") -> drawOlaf(canvas, w, h, paint)
            else -> drawMickey(canvas, w, h, paint, key)
        }
    }

    private fun drawMickey(canvas: Canvas, w: Int, h: Int, paint: Paint, key: String) {
        val step = stepOf(key)
        val cx = w / 2f
        if (include(step, 1)) {
            canvas.drawCircle(cx, h * 0.42f, w * 0.18f, paint)
        }
        if (include(step, 2)) {
            canvas.drawCircle(cx - w * 0.2f, h * 0.22f, w * 0.12f, paint)
            canvas.drawCircle(cx + w * 0.2f, h * 0.22f, w * 0.12f, paint)
        }
        if (include(step, 3)) {
            canvas.drawOval(RectF(cx - w * 0.1f, h * 0.38f, cx - w * 0.02f, h * 0.46f), paint)
            canvas.drawOval(RectF(cx + w * 0.02f, h * 0.38f, cx + w * 0.1f, h * 0.46f), paint)
            canvas.drawOval(RectF(cx - w * 0.04f, h * 0.48f, cx + w * 0.04f, h * 0.56f), paint)
        }
        if (include(step, 4)) {
            canvas.drawRect(cx - w * 0.12f, h * 0.6f, cx + w * 0.12f, h * 0.78f, paint)
            canvas.drawCircle(cx - w * 0.14f, h * 0.82f, w * 0.08f, paint)
            canvas.drawCircle(cx + w * 0.14f, h * 0.82f, w * 0.08f, paint)
            canvas.drawLine(cx - w * 0.12f, h * 0.65f, cx - w * 0.22f, h * 0.72f, paint)
            canvas.drawLine(cx + w * 0.12f, h * 0.65f, cx + w * 0.22f, h * 0.72f, paint)
        }
    }

    private fun drawElsa(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawOval(RectF(cx - w * 0.1f, h * 0.18f, cx + w * 0.1f, h * 0.38f), paint)
        // long braid
        val braid = Path().apply {
            moveTo(cx + w * 0.08f, h * 0.28f)
            cubicTo(cx + w * 0.25f, h * 0.4f, cx + w * 0.15f, h * 0.6f, cx + w * 0.22f, h * 0.78f)
        }
        canvas.drawPath(braid, paint)
        canvas.drawCircle(cx - w * 0.04f, h * 0.26f, 5f, paint)
        canvas.drawCircle(cx + w * 0.04f, h * 0.26f, 5f, paint)
        canvas.drawArc(RectF(cx - w * 0.04f, h * 0.28f, cx + w * 0.04f, h * 0.34f), 20f, 140f, false, paint)
        // gown
        val gown = Path().apply {
            moveTo(cx - w * 0.08f, h * 0.4f)
            lineTo(cx + w * 0.08f, h * 0.4f)
            lineTo(cx + w * 0.22f, h * 0.9f)
            lineTo(cx - w * 0.22f, h * 0.9f)
            close()
        }
        canvas.drawPath(gown, paint)
        canvas.drawLine(cx - w * 0.08f, h * 0.45f, cx - w * 0.18f, h * 0.55f, paint)
        canvas.drawLine(cx + w * 0.08f, h * 0.45f, cx + w * 0.18f, h * 0.55f, paint)
        // snowflake
        drawSnowflake(canvas, cx - w * 0.28f, h * 0.2f, w * 0.05f, paint)
    }

    private fun drawStitch(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawOval(RectF(cx - w * 0.16f, h * 0.32f, cx + w * 0.16f, h * 0.58f), paint)
        // big ears
        canvas.drawOval(RectF(cx - w * 0.32f, h * 0.18f, cx - w * 0.1f, h * 0.48f), paint)
        canvas.drawOval(RectF(cx + w * 0.1f, h * 0.18f, cx + w * 0.32f, h * 0.48f), paint)
        canvas.drawOval(RectF(cx - w * 0.1f, h * 0.4f, cx - w * 0.02f, h * 0.5f), paint)
        canvas.drawOval(RectF(cx + w * 0.02f, h * 0.4f, cx + w * 0.1f, h * 0.5f), paint)
        canvas.drawOval(RectF(cx - w * 0.04f, h * 0.5f, cx + w * 0.04f, h * 0.56f), paint)
        canvas.drawOval(RectF(cx - w * 0.14f, h * 0.58f, cx + w * 0.14f, h * 0.82f), paint)
        canvas.drawLine(cx - w * 0.14f, h * 0.65f, cx - w * 0.24f, h * 0.75f, paint)
        canvas.drawLine(cx + w * 0.14f, h * 0.65f, cx + w * 0.24f, h * 0.75f, paint)
        // notches on ear
        canvas.drawLine(cx - w * 0.28f, h * 0.28f, cx - w * 0.22f, h * 0.32f, paint)
    }

    private fun drawBaymax(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawOval(RectF(cx - w * 0.16f, h * 0.12f, cx + w * 0.16f, h * 0.38f), paint)
        canvas.drawOval(RectF(cx - w * 0.22f, h * 0.35f, cx + w * 0.22f, h * 0.78f), paint)
        canvas.drawLine(cx - w * 0.06f, h * 0.24f, cx + w * 0.06f, h * 0.24f, paint)
        canvas.drawCircle(cx - w * 0.06f, h * 0.24f, 4f, paint)
        canvas.drawCircle(cx + w * 0.06f, h * 0.24f, 4f, paint)
        canvas.drawOval(RectF(cx - w * 0.32f, h * 0.42f, cx - w * 0.18f, h * 0.62f), paint)
        canvas.drawOval(RectF(cx + w * 0.18f, h * 0.42f, cx + w * 0.32f, h * 0.62f), paint)
        canvas.drawOval(RectF(cx - w * 0.14f, h * 0.75f, cx - w * 0.02f, h * 0.9f), paint)
        canvas.drawOval(RectF(cx + w * 0.02f, h * 0.75f, cx + w * 0.14f, h * 0.9f), paint)
    }

    private fun drawPrincess(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawCircle(cx, h * 0.28f, w * 0.1f, paint)
        // crown
        val crown = Path().apply {
            moveTo(cx - w * 0.1f, h * 0.2f)
            lineTo(cx - w * 0.06f, h * 0.1f)
            lineTo(cx - w * 0.02f, h * 0.18f)
            lineTo(cx, h * 0.08f)
            lineTo(cx + w * 0.02f, h * 0.18f)
            lineTo(cx + w * 0.06f, h * 0.1f)
            lineTo(cx + w * 0.1f, h * 0.2f)
        }
        canvas.drawPath(crown, paint)
        canvas.drawCircle(cx - w * 0.04f, h * 0.26f, 5f, paint)
        canvas.drawCircle(cx + w * 0.04f, h * 0.26f, 5f, paint)
        canvas.drawArc(RectF(cx - w * 0.04f, h * 0.28f, cx + w * 0.04f, h * 0.34f), 20f, 140f, false, paint)
        val dress = Path().apply {
            moveTo(cx - w * 0.08f, h * 0.4f)
            lineTo(cx + w * 0.08f, h * 0.4f)
            lineTo(cx + w * 0.25f, h * 0.9f)
            lineTo(cx - w * 0.25f, h * 0.9f)
            close()
        }
        canvas.drawPath(dress, paint)
        canvas.drawLine(cx - w * 0.08f, h * 0.45f, cx - w * 0.18f, h * 0.58f, paint)
        canvas.drawLine(cx + w * 0.08f, h * 0.45f, cx + w * 0.18f, h * 0.58f, paint)
    }

    private fun drawDonald(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawCircle(cx, h * 0.4f, w * 0.14f, paint)
        // sailor hat
        canvas.drawOval(RectF(cx - w * 0.16f, h * 0.22f, cx + w * 0.16f, h * 0.34f), paint)
        canvas.drawRect(cx - w * 0.04f, h * 0.14f, cx + w * 0.04f, h * 0.26f, paint)
        // beak
        val beak = Path().apply {
            moveTo(cx - w * 0.04f, h * 0.42f)
            lineTo(cx + w * 0.2f, h * 0.4f)
            lineTo(cx - w * 0.04f, h * 0.5f)
            close()
        }
        canvas.drawPath(beak, paint)
        canvas.drawCircle(cx - w * 0.05f, h * 0.36f, 5f, paint)
        canvas.drawCircle(cx + w * 0.05f, h * 0.36f, 5f, paint)
        canvas.drawOval(RectF(cx - w * 0.12f, h * 0.54f, cx + w * 0.12f, h * 0.78f), paint)
        canvas.drawLine(cx - w * 0.12f, h * 0.6f, cx - w * 0.22f, h * 0.7f, paint)
        canvas.drawLine(cx + w * 0.12f, h * 0.6f, cx + w * 0.22f, h * 0.7f, paint)
        // bow tie
        val bow = Path().apply {
            moveTo(cx, h * 0.54f)
            lineTo(cx - w * 0.08f, h * 0.5f)
            lineTo(cx - w * 0.08f, h * 0.58f)
            close()
            moveTo(cx, h * 0.54f)
            lineTo(cx + w * 0.08f, h * 0.5f)
            lineTo(cx + w * 0.08f, h * 0.58f)
            close()
        }
        canvas.drawPath(bow, paint)
    }

    private fun drawPooh(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawCircle(cx, h * 0.32f, w * 0.14f, paint)
        canvas.drawCircle(cx - w * 0.12f, h * 0.22f, w * 0.05f, paint)
        canvas.drawCircle(cx + w * 0.12f, h * 0.22f, w * 0.05f, paint)
        canvas.drawCircle(cx - w * 0.05f, h * 0.3f, 6f, paint)
        canvas.drawCircle(cx + w * 0.05f, h * 0.3f, 6f, paint)
        canvas.drawOval(RectF(cx - w * 0.04f, h * 0.34f, cx + w * 0.04f, h * 0.4f), paint)
        canvas.drawOval(RectF(cx - w * 0.16f, h * 0.46f, cx + w * 0.16f, h * 0.78f), paint)
        canvas.drawLine(cx - w * 0.16f, h * 0.55f, cx - w * 0.26f, h * 0.65f, paint)
        canvas.drawLine(cx + w * 0.16f, h * 0.55f, cx + w * 0.26f, h * 0.65f, paint)
        // shirt hem
        canvas.drawLine(cx - w * 0.16f, h * 0.58f, cx + w * 0.16f, h * 0.58f, paint)
    }

    private fun drawOlaf(canvas: Canvas, w: Int, h: Int, paint: Paint) {
        val cx = w / 2f
        canvas.drawCircle(cx, h * 0.28f, w * 0.1f, paint)
        canvas.drawOval(RectF(cx - w * 0.12f, h * 0.38f, cx + w * 0.12f, h * 0.58f), paint)
        canvas.drawOval(RectF(cx - w * 0.14f, h * 0.56f, cx + w * 0.14f, h * 0.82f), paint)
        // twig hair
        canvas.drawLine(cx, h * 0.18f, cx - w * 0.06f, h * 0.08f, paint)
        canvas.drawLine(cx, h * 0.18f, cx + w * 0.04f, h * 0.06f, paint)
        canvas.drawLine(cx, h * 0.18f, cx + w * 0.08f, h * 0.1f, paint)
        canvas.drawCircle(cx - w * 0.04f, h * 0.26f, 4f, paint)
        canvas.drawCircle(cx + w * 0.04f, h * 0.26f, 4f, paint)
        val nose = Path().apply {
            moveTo(cx, h * 0.28f)
            lineTo(cx + w * 0.14f, h * 0.3f)
            lineTo(cx, h * 0.32f)
            close()
        }
        canvas.drawPath(nose, paint)
        canvas.drawLine(cx - w * 0.12f, h * 0.45f, cx - w * 0.24f, h * 0.4f, paint)
        canvas.drawLine(cx + w * 0.12f, h * 0.45f, cx + w * 0.24f, h * 0.4f, paint)
    }

    private fun drawSnowflake(canvas: Canvas, cx: Float, cy: Float, r: Float, paint: Paint) {
        for (i in 0 until 6) {
            val a = Math.toRadians((i * 60).toDouble())
            canvas.drawLine(
                cx, cy,
                cx + (cos(a) * r).toFloat(),
                cy + (sin(a) * r).toFloat(),
                paint
            )
        }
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
}
