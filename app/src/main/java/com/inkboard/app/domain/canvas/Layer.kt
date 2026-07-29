package com.inkboard.app.domain.canvas

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import java.util.UUID

data class Layer(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val bitmap: Bitmap,
    var isVisible: Boolean = true,
    var isLocked: Boolean = false,
    var opacity: Float = 1f,
    val isBackground: Boolean = false
) {
    fun copyBitmap(): Bitmap = bitmap.copy(bitmap.config ?: Bitmap.Config.ARGB_8888, true)

    companion object {
        const val MAX_LAYERS = 5

        fun createEmpty(
            name: String,
            width: Int,
            height: Int,
            backgroundColor: Int? = null,
            isBackground: Boolean = false
        ): Layer {
            val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
            if (backgroundColor != null) {
                Canvas(bitmap).drawColor(backgroundColor)
            } else {
                Canvas(bitmap).drawColor(Color.TRANSPARENT)
            }
            return Layer(
                name = name,
                bitmap = bitmap,
                isBackground = isBackground,
                isLocked = isBackground
            )
        }
    }
}
