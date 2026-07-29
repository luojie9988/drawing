package com.inkboard.app.feature.navigation

object Routes {
    const val GALLERY = "gallery"
    const val LESSONS = "lessons"
    const val SETTINGS = "settings"
    const val NEW_CANVAS = "new_canvas"
    const val EDITOR = "editor/{projectId}?lessonId={lessonId}"

    fun editor(projectId: String, lessonId: String? = null): String {
        return if (lessonId.isNullOrBlank()) {
            "editor/$projectId?lessonId="
        } else {
            "editor/$projectId?lessonId=$lessonId"
        }
    }
}
