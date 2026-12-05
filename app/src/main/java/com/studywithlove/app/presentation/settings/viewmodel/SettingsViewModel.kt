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
    val selectedLanguage: String = "ru",
    val booleans: Map<String, Boolean> = emptyMap(),
    val strings: Map<String, String> = emptyMap(),
    val integers: Map<String, Int> = emptyMap()
)

class SettingsViewModel(application: Application) : AndroidViewModel(application) {
    private val preferences = application.getSharedPreferences(StudyPreferences.FILE_NAME, Context.MODE_PRIVATE)

    private val booleanDefaults = mapOf(
        "mascot_enabled" to true, "reduce_motion" to false, "scheduled_dark_enabled" to false,
        "notifications_enabled" to true, "quiet_hours_enabled" to false, "weekly_report_enabled" to true,
        "future_letters_enabled" to true, "evening_rest_enabled" to false, "do_not_disturb" to false,
        "haptics_enabled" to true, "topic_sound_enabled" to true, "timer_sound_enabled" to true,
        "correct_answer_sound_enabled" to true, "timer_notification_enabled" to true,
        "ambience_autostart" to false, "show_correct_immediately" to true,
        "streak_protection_enabled" to false
    )
    private val stringDefaults = mapOf(
        "display_name" to "", "profile_gender" to "female", "address_style" to "you", "onboarding_avatar" to "🌸",
        "app_font" to "sans", "scheduled_dark_start" to "21:00", "scheduled_dark_end" to "07:00",
        "quiet_hours_start" to "22:00", "quiet_hours_end" to "08:00"
    )
    private val integerDefaults = mapOf(
        "weekly_goal_minutes" to 300, "reminder_repeat_minutes" to 0,
        "completion_sound_volume" to 55, "weakness_review_interval_days" to 1
    )

    private val _uiState = MutableStateFlow(readState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    private fun readState(): SettingsUiState = SettingsUiState(
        selectedTheme = preferences.getString(StudyPreferences.KEY_THEME, "lavender") ?: "lavender",
        selectedLanguage = preferences.getString(StudyPreferences.KEY_LANGUAGE, "ru") ?: "ru",
        booleans = booleanDefaults.mapValues { (key, fallback) -> preferences.getBoolean(key, fallback) },
        strings = stringDefaults.mapValues { (key, fallback) -> preferences.getString(key, fallback) ?: fallback },
        integers = integerDefaults.mapValues { (key, fallback) -> preferences.getInt(key, fallback) }
    )

    private fun refresh() { _uiState.value = readState() }

    fun selectTheme(key: String) {
        if (key !in StudyPreferences.THEME_KEYS) return
        preferences.edit().putString(StudyPreferences.KEY_THEME, key).remove("app_accent_color").apply()
        refresh()
    }

    fun selectLanguage(key: String) {
        if (key !in StudyPreferences.LANGUAGE_KEYS) return
        preferences.edit().putString(StudyPreferences.KEY_LANGUAGE, key).apply()
        refresh()
    }

    fun setBoolean(key: String, value: Boolean) {
        if (key !in booleanDefaults) return
        preferences.edit().putBoolean(key, value).apply()
        refresh()
    }

    fun setString(key: String, value: String) {
        if (key !in stringDefaults || value.length > 120) return
        preferences.edit().putString(key, value).apply()
        refresh()
    }

    fun setInteger(key: String, value: Int) {
        val valid = when (key) {
            "weekly_goal_minutes" -> value in 30..10080
            "reminder_repeat_minutes" -> value in setOf(0, 5, 10, 15, 30)
            "completion_sound_volume" -> value in 0..100
            "weakness_review_interval_days" -> value in setOf(1, 3, 7, 14)
            else -> false
        }
        if (!valid) return
        preferences.edit().putInt(key, value).apply()
        refresh()
    }
}
