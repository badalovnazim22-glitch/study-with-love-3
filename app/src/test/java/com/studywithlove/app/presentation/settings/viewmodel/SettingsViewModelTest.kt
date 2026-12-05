package com.studywithlove.app.presentation.settings.viewmodel

import android.app.Application
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.studywithlove.app.StudyPreferences
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class SettingsViewModelTest {
    private lateinit var application: Application

    @Before
    fun setUp() {
        application = ApplicationProvider.getApplicationContext()
        application.getSharedPreferences(StudyPreferences.FILE_NAME, Context.MODE_PRIVATE)
            .edit()
            .clear()
            .commit()
    }

    @Test
    fun loadsExistingThemeAndLanguage() {
        application.getSharedPreferences(StudyPreferences.FILE_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(StudyPreferences.KEY_THEME, "sky")
            .putString(StudyPreferences.KEY_LANGUAGE, "az")
            .commit()

        val viewModel = SettingsViewModel(application)

        assertEquals("sky", viewModel.uiState.value.selectedTheme)
        assertEquals("az", viewModel.uiState.value.selectedLanguage)
    }

    @Test
    fun selectingThemePersistsAndPublishesState() {
        val viewModel = SettingsViewModel(application)

        viewModel.selectTheme("mint")

        assertEquals("mint", viewModel.uiState.value.selectedTheme)
        assertEquals(
            "mint",
            application.getSharedPreferences(StudyPreferences.FILE_NAME, Context.MODE_PRIVATE)
                .getString(StudyPreferences.KEY_THEME, null)
        )
    }

    @Test
    fun selectingLanguagePersistsAndPublishesState() {
        val viewModel = SettingsViewModel(application)

        viewModel.selectLanguage("en")

        assertEquals("en", viewModel.uiState.value.selectedLanguage)
        assertEquals(
            "en",
            application.getSharedPreferences(StudyPreferences.FILE_NAME, Context.MODE_PRIVATE)
                .getString(StudyPreferences.KEY_LANGUAGE, null)
        )
    }

    @Test
    fun unsupportedValuesAreIgnored() {
        val viewModel = SettingsViewModel(application)
        val original = viewModel.uiState.value

        viewModel.selectTheme("unknown")
        viewModel.selectLanguage("fr")

        assertEquals(original, viewModel.uiState.value)
        assertNotEquals("unknown", viewModel.uiState.value.selectedTheme)
    }
}
