package com.inkboard.app.domain.lesson

enum class LessonType {
    COLORING,
    TRACING,
    STEP_BY_STEP
}

enum class LessonCategory(val label: String) {
    SKETCH("简笔画"),
    BASICS("基础练习"),
    CIRCUS("马戏团"),
    DELTA("三角洲"),
    MARVEL("漫威"),
    DISNEY("迪士尼")
}

data class LessonStep(
    val title: String,
    val hint: String,
    val referenceAsset: String? = null
)

data class Lesson(
    val id: String,
    val title: String,
    val description: String,
    val type: LessonType,
    val difficulty: Int,
    val coverAsset: String,
    val lineArtAsset: String? = null,
    val referenceAsset: String? = null,
    val canvasWidth: Int = 1600,
    val canvasHeight: Int = 1200,
    val steps: List<LessonStep> = emptyList()
) {
    val category: LessonCategory
        get() = when {
            coverAsset.startsWith("sketch_") || id.contains("sketch_") ->
                LessonCategory.SKETCH
            coverAsset.startsWith("tadc_") || id.contains("_tadc_") || id.contains("tadc_") ->
                LessonCategory.CIRCUS
            coverAsset.startsWith("delta_") || id.contains("_delta_") || id.contains("delta_") ->
                LessonCategory.DELTA
            coverAsset.startsWith("mv_") || id.contains("_mv_") || id.contains("mv_") ->
                LessonCategory.MARVEL
            coverAsset.startsWith("ds_") || id.contains("_ds_") || id.contains("ds_") ->
                LessonCategory.DISNEY
            else -> LessonCategory.BASICS
        }
}

data class LessonProgress(
    val lessonId: String,
    val completed: Boolean = false,
    val currentStep: Int = 0
)
