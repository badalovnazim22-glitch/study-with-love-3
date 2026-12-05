package com.studywithlove.app

/**
 * Stable SharedPreferences keys shared by the legacy Java screens and new Kotlin features.
 * Keep these values compatible with existing installations.
 */
object StudyPreferences {
    const val FILE_NAME = "study_progress"
    const val KEY_THEME = "app_theme"
    const val KEY_LANGUAGE = "app_language"
    val THEME_KEYS = setOf(
        "pink", "lavender", "lilac", "mint", "night", "white",
        "brown", "gold", "luxury", "sky", "peach", "red", "lv", "system"
    )
    val LANGUAGE_KEYS = setOf("ru", "en", "az")
}
