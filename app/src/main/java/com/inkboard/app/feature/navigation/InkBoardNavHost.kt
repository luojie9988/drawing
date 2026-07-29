package com.inkboard.app.feature.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.inkboard.app.feature.editor.EditorScreen
import com.inkboard.app.feature.gallery.GalleryScreen
import com.inkboard.app.feature.gallery.NewCanvasScreen
import com.inkboard.app.feature.lesson.LessonScreen
import com.inkboard.app.feature.settings.SettingsScreen

@Composable
fun InkBoardNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.GALLERY) {
        composable(Routes.GALLERY) {
            GalleryScreen(
                onNewCanvas = { navController.navigate(Routes.NEW_CANVAS) },
                onOpenProject = { id -> navController.navigate(Routes.editor(id)) },
                onLessons = { navController.navigate(Routes.LESSONS) },
                onSettings = { navController.navigate(Routes.SETTINGS) }
            )
        }
        composable(Routes.NEW_CANVAS) {
            NewCanvasScreen(
                onBack = { navController.popBackStack() },
                onCreated = { id ->
                    navController.navigate(Routes.editor(id)) {
                        popUpTo(Routes.GALLERY)
                    }
                }
            )
        }
        composable(Routes.LESSONS) {
            LessonScreen(
                onBack = { navController.popBackStack() },
                onStartLesson = { projectId, lessonId ->
                    navController.navigate(Routes.editor(projectId, lessonId)) {
                        popUpTo(Routes.GALLERY)
                    }
                }
            )
        }
        composable(Routes.SETTINGS) {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
        composable(
            route = Routes.EDITOR,
            arguments = listOf(
                navArgument("projectId") { type = NavType.StringType },
                navArgument("lessonId") {
                    type = NavType.StringType
                    defaultValue = ""
                    nullable = true
                }
            )
        ) { entry ->
            val projectId = entry.arguments?.getString("projectId").orEmpty()
            val lessonId = entry.arguments?.getString("lessonId").orEmpty().ifBlank { null }
            EditorScreen(
                projectId = projectId,
                lessonId = lessonId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
