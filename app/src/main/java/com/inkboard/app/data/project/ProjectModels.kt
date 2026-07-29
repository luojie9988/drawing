package com.inkboard.app.data.project

data class LayerMeta(
    val id: String,
    val name: String,
    val fileName: String,
    val isVisible: Boolean = true,
    val isLocked: Boolean = false,
    val opacity: Float = 1f,
    val isBackground: Boolean = false
)

data class ProjectFile(
    val id: String,
    val name: String,
    val width: Int,
    val height: Int,
    val backgroundColor: Int,
    val createdAt: Long,
    val updatedAt: Long,
    val activeLayerId: String,
    val layers: List<LayerMeta>,
    val lessonId: String? = null,
    val lessonStep: Int = 0,
    val showReference: Boolean = true
)

data class ProjectSummary(
    val id: String,
    val name: String,
    val width: Int,
    val height: Int,
    val updatedAt: Long,
    val createdAt: Long,
    val thumbPath: String?,
    val lessonId: String? = null
)
