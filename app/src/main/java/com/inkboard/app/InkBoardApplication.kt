package com.inkboard.app

import android.app.Application
import com.inkboard.app.data.SettingsRepository
import com.inkboard.app.data.lesson.LessonRepository
import com.inkboard.app.data.project.ProjectRepository

class InkBoardApplication : Application() {
    lateinit var projectRepository: ProjectRepository
        private set
    lateinit var lessonRepository: LessonRepository
        private set
    lateinit var settingsRepository: SettingsRepository
        private set

    override fun onCreate() {
        super.onCreate()
        com.inkboard.app.data.lesson.LessonImageStore.init(this)
        projectRepository = ProjectRepository(this)
        lessonRepository = LessonRepository()
        settingsRepository = SettingsRepository(this)
    }
}

val Application.inkBoard: InkBoardApplication
    get() = this as InkBoardApplication
