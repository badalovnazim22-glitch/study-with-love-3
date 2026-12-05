package com.studywithlove.app.presentation.settings.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import com.studywithlove.app.StudyPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class SettingsUiState(
    val selectedTheme: String = "lavender",
    val selectedLanguage: String = "ru"
)

/**
 * First Compose feature ViewModel.
 * Uses the same SharedPreferences file and keys as the legacy Java Settings screen.
 */
class SettingsViewModel(application: Application) : AndroidViewModel(application) {
    private val preferences = application.getSharedPreferences(
        StudyPreferences.FILE_NAME,
        Context.MODE_PRIVATE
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
