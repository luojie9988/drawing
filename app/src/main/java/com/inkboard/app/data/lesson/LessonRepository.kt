package com.inkboard.app.data.lesson

import android.graphics.Bitmap
import android.graphics.Color
import com.inkboard.app.domain.canvas.DrawingDocument
import com.inkboard.app.domain.canvas.Layer
import com.inkboard.app.domain.lesson.Lesson
import com.inkboard.app.domain.lesson.LessonType

class LessonRepository {
    fun all(): List<Lesson> = LessonCatalog.lessons

    fun get(id: String): Lesson? = LessonCatalog.find(id)

    fun createDocumentForLesson(lesson: Lesson): Pair<DrawingDocument, Bitmap?> {
        val bg = Layer.createEmpty(
            name = "背景",
            width = lesson.canvasWidth,
            height = lesson.canvasHeight,
            backgroundColor = Color.WHITE,
            isBackground = true
        )

        val layers = mutableListOf(bg)

        return when (lesson.type) {
            LessonType.COLORING -> {
                val lineKey = lesson.lineArtAsset ?: lesson.coverAsset
                val lineArt = LineArtGenerator.create(lineKey, lesson.canvasWidth, lesson.canvasHeight)
                val lineLayer = Layer(
                    name = "线稿",
                    bitmap = lineArt,
                    isLocked = true,
                    isBackground = false
                )
                val colorLayer = Layer.createEmpty("涂色", lesson.canvasWidth, lesson.canvasHeight)
                layers.add(colorLayer)
                layers.add(lineLayer)
                val doc = DrawingDocument(
                    width = lesson.canvasWidth,
                    height = lesson.canvasHeight,
                    initialLayers = layers
                )
                doc.setActiveLayer(colorLayer.id)
                doc to null
            }

            LessonType.TRACING -> {
                val drawLayer = Layer.createEmpty("描摹", lesson.canvasWidth, lesson.canvasHeight)
                layers.add(drawLayer)
                val reference = LineArtGenerator.create(
                    lesson.referenceAsset ?: lesson.coverAsset,
                    lesson.canvasWidth,
                    lesson.canvasHeight,
                    asReference = true
                )
                val doc = DrawingDocument(
                    width = lesson.canvasWidth,
                    height = lesson.canvasHeight,
                    initialLayers = layers
                )
                doc.setActiveLayer(drawLayer.id)
                doc to reference
            }

            LessonType.STEP_BY_STEP -> {
                val drawLayer = Layer.createEmpty("练习", lesson.canvasWidth, lesson.canvasHeight)
                layers.add(drawLayer)
                val stepKey = lesson.steps.firstOrNull()?.referenceAsset
                    ?: lesson.referenceAsset
                    ?: lesson.coverAsset
                val reference = LineArtGenerator.create(
                    stepKey,
                    lesson.canvasWidth,
                    lesson.canvasHeight,
                    asReference = true
                )
                val doc = DrawingDocument(
                    width = lesson.canvasWidth,
                    height = lesson.canvasHeight,
                    initialLayers = layers
                )
                doc.setActiveLayer(drawLayer.id)
                doc to reference
            }
        }
    }

    fun referenceForStep(lesson: Lesson, stepIndex: Int): Bitmap {
        val key = when (lesson.type) {
            LessonType.STEP_BY_STEP -> {
                lesson.steps.getOrNull(stepIndex)?.referenceAsset
                    ?: lesson.referenceAsset
                    ?: lesson.coverAsset
            }
            else -> lesson.referenceAsset ?: lesson.coverAsset
        }
        return LineArtGenerator.create(
            key,
            lesson.canvasWidth,
            lesson.canvasHeight,
            asReference = true
        )
    }

    fun coverBitmap(lesson: Lesson, size: Int = 512): Bitmap {
        val src = LineArtGenerator.create(lesson.coverAsset, size, size)
        // subtle tinted paper background already white
        return src
    }
}
