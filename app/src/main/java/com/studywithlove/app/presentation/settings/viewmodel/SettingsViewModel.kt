package com.studywithlove.app.presentation.settings.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class SettingsUiState(
    val selectedTheme: String = "lavender",
    val selectedLanguage: String = "ru"
)

/**
 * First Compose feature ViewModel.
 *
 * Reads and writes the same SharedPreferences file and keys as the legacy
 * Settings screen, so both implementations see the same values.
 */
class SettingsViewModel(application: Application) : AndroidViewModel(application) {
    private val preferences = application.getSharedPreferences(
        StudyPreferences.FILE_NAME,
        Application.MODE_PRIVATE
    )

    private val _uiState = MutableStateFlow(readState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    private fun readState() = SettingsUiState(
        selectedTheme = preferences.getString(StudyPreferences.KEY_THEME, "lavender") ?: "lavender",
        selectedLanguage = preferences.getString(StudyPreferences.KEY_LANGUAGE, "ru") ?: "ru"
    )

    fun selectTheme(themeKey: String) {
        if (themeKey !in StudyPreferences.THEME_KEYS) return
        preferences.edit()
            .putString(StudyPreferences.KEY_THEME, themeKey)
            .remove("app_accent_color")
            .apply()
        _uiState.value = readState()
    }

    fun selectLanguage(languageKey: String) {
        if (languageKey !in StudyPreferences.LANGUAGE_KEYS) return
        preferences.edit()
            .putString(StudyPreferences.KEY_LANGUAGE, languageKey)
            .apply()
        _uiState.value = readState()
    }
}

/** Constants shared with the existing Java Settings implementation. */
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
