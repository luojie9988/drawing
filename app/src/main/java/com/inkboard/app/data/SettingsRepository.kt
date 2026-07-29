package com.inkboard.app.data

import android.content.Context

class SettingsRepository(context: Context) {
    private val prefs = context.getSharedPreferences("inkboard_settings", Context.MODE_PRIVATE)

    var defaultBrushSize: Float
        get() = prefs.getFloat(KEY_BRUSH_SIZE, 12f)
        set(value) = prefs.edit().putFloat(KEY_BRUSH_SIZE, value).apply()

    var autoSaveSeconds: Int
        get() = prefs.getInt(KEY_AUTO_SAVE, 30)
        set(value) = prefs.edit().putInt(KEY_AUTO_SAVE, value).apply()

    var pressureEnabled: Boolean
        get() = prefs.getBoolean(KEY_PRESSURE, true)
        set(value) = prefs.edit().putBoolean(KEY_PRESSURE, value).apply()

    var largeText: Boolean
        get() = prefs.getBoolean(KEY_LARGE_TEXT, false)
        set(value) = prefs.edit().putBoolean(KEY_LARGE_TEXT, value).apply()

    fun loadCustomColors(): List<Int> {
        val raw = prefs.getString(KEY_CUSTOM_COLORS, null) ?: return emptyList()
        return raw.split(',')
            .mapNotNull { it.trim().toIntOrNull() }
            .take(MAX_CUSTOM)
    }

    fun saveCustomColors(argbList: List<Int>) {
        val value = argbList.take(MAX_CUSTOM).joinToString(",")
        prefs.edit().putString(KEY_CUSTOM_COLORS, value).apply()
    }

    companion object {
        private const val KEY_BRUSH_SIZE = "brush_size"
        private const val KEY_AUTO_SAVE = "auto_save"
        private const val KEY_PRESSURE = "pressure"
        private const val KEY_LARGE_TEXT = "large_text"
        private const val KEY_CUSTOM_COLORS = "custom_colors"
        const val MAX_CUSTOM = 16
    }
}
