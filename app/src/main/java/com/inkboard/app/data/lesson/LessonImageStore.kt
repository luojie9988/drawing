package com.inkboard.app.data.lesson

import android.content.Context
import android.content.res.AssetManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.Paint
import android.graphics.RectF
import java.io.File
import kotlin.math.min

/**
 * 优先加载本地线稿图（你自己准备的图片），找不到再回退程序生成。
 *
 * 查找顺序：
 * 1. 手机：Android/data/com.inkboard.app/files/lessons/
 * 2. 工程：app/src/main/assets/lessons/
 *
 * 文件名与课程 coverAsset 一致，例如 tadc_pomni.png、mv_spider.png
 */
object LessonImageStore {
    @Volatile
    private var appContext: Context? = null

    @Volatile
    private var assets: AssetManager? = null

    fun init(context: Context) {
        val app = context.applicationContext
        appContext = app
        assets = app.assets
        // 确保目录存在，方便家长用文件管理器往里放图
        File(app.filesDir, "lessons").mkdirs()
        app.getExternalFilesDir(null)?.let { File(it, "lessons").mkdirs() }
    }

    fun lessonsFolders(): List<File> {
        val ctx = appContext ?: return emptyList()
        return listOfNotNull(
            File(ctx.filesDir, "lessons"),
            ctx.getExternalFilesDir(null)?.let { File(it, "lessons") }
        )
    }

    fun load(key: String, width: Int, height: Int, asReference: Boolean): Bitmap? {
        val names = fileStems(key)
        for (stem in names) {
            for (folder in lessonsFolders()) {
                for (ext in listOf("png", "webp", "jpg", "jpeg")) {
                    val file = File(folder, "$stem.$ext")
                    if (!file.exists()) continue
                    decodeFile(file)?.let { raw ->
                        return prepare(raw, width, height, asReference)
                    }
                }
            }
            val am = assets ?: continue
            for (ext in listOf("png", "webp", "jpg", "jpeg")) {
                val assetPath = "lessons/$stem.$ext"
                try {
                    am.open(assetPath).use { stream ->
                        val raw = BitmapFactory.decodeStream(stream) ?: return@use
                        return prepare(raw, width, height, asReference)
                    }
                } catch (_: Exception) {
                    // next
                }
            }
        }
        return null
    }

    private fun fileStems(key: String): List<String> {
        val base = key.substringBeforeLast("_step").ifBlank { key }
        return linkedSetOf(key, base).toList()
    }

    private fun decodeFile(file: File): Bitmap? {
        return try {
            BitmapFactory.decodeFile(file.absolutePath)
        } catch (_: Exception) {
            null
        }
    }

    private fun prepare(raw: Bitmap, width: Int, height: Int, asReference: Boolean): Bitmap {
        val knocked = knockOutPaper(raw)
        if (raw !== knocked) raw.recycle()
        val fitted = fitToCanvas(knocked, width, height)
        if (knocked !== fitted) knocked.recycle()
        return if (asReference) asGhostReference(fitted) else fitted
    }

    /** 涂色页白底变透明，深色保留为描边。 */
    private fun knockOutPaper(source: Bitmap): Bitmap {
        val w = source.width
        val h = source.height
        val src = if (source.config == Bitmap.Config.ARGB_8888) {
            source
        } else {
            source.copy(Bitmap.Config.ARGB_8888, false)
        }
        val pixels = IntArray(w * h)
        src.getPixels(pixels, 0, w, 0, 0, w, h)
        for (i in pixels.indices) {
            val c = pixels[i]
            val a = Color.alpha(c)
            val r = Color.red(c)
            val g = Color.green(c)
            val b = Color.blue(c)
            val lum = (r * 3 + g * 4 + b) / 8
            when {
                a < 16 -> pixels[i] = Color.TRANSPARENT
                lum >= 235 -> pixels[i] = Color.TRANSPARENT
                lum >= 200 -> {
                    val alpha = ((235 - lum) * 255 / 35).coerceIn(0, 180)
                    pixels[i] = Color.argb(alpha, 30, 30, 30)
                }
                else -> {
                    val ink = (lum * 0.35f).toInt().coerceIn(0, 55)
                    pixels[i] = Color.rgb(ink, ink, ink)
                }
            }
        }
        val out = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        out.setPixels(pixels, 0, w, 0, 0, w, h)
        if (src !== source) src.recycle()
        return out
    }

    private fun fitToCanvas(source: Bitmap, width: Int, height: Int): Bitmap {
        val out = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(out)
        val scale = min(width / source.width.toFloat(), height / source.height.toFloat()) * 0.92f
        val dw = source.width * scale
        val dh = source.height * scale
        val left = (width - dw) / 2f
        val top = (height - dh) / 2f
        val paint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
        canvas.drawBitmap(source, null, RectF(left, top, left + dw, top + dh), paint)
        return out
    }

    private fun asGhostReference(source: Bitmap): Bitmap {
        val out = source.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(out)
        val paint = Paint().apply {
            colorFilter = ColorMatrixColorFilter(
                ColorMatrix(
                    floatArrayOf(
                        0.4f, 0f, 0f, 0f, 40f,
                        0f, 0.45f, 0f, 0f, 50f,
                        0f, 0f, 0.55f, 0f, 70f,
                        0f, 0f, 0f, 0.55f, 0f
                    )
                )
            )
        }
        canvas.drawBitmap(out, 0f, 0f, paint)
        return out
    }
}
