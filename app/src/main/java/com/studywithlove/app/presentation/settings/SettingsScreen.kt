package com.studywithlove.app.presentation.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.activity.compose.setContent
import com.studywithlove.app.design.StudyGlassCard
import com.studywithlove.app.design.StudyLoveColors
import com.studywithlove.app.design.StudyWithLoveTheme
import com.studywithlove.app.presentation.settings.viewmodel.SettingsViewModel
import java.util.function.Consumer

private data class ThemeOption(val key: String, val title: String, val colors: List<Color>)

private val themeOptions = listOf(
    ThemeOption("lavender", "Лавандовая", listOf(Color(0xFFB6A4EF), Color(0xFF7561BC))),
    ThemeOption("lilac", "Сиреневая", listOf(Color(0xFFD4B7F4), Color(0xFF9873C9))),
    ThemeOption("mint", "Мятная", listOf(Color(0xFFB5E4D0), Color(0xFF5FA88D))),
    ThemeOption("night", "Тёмная", listOf(Color(0xFF55516E), Color(0xFF242235))),
    ThemeOption("white", "Белая", listOf(Color(0xFFFFFFFF), Color(0xFFDDE7F4))),
    ThemeOption("sky", "Небесная", listOf(Color(0xFFB9E4FF), Color(0xFF6EAEDC))),
    ThemeOption("pink", "Розовая", listOf(Color(0xFFFFC9DA), Color(0xFFDE82A5))),
    ThemeOption("brown", "Кофейная", listOf(Color(0xFFD8B99D), Color(0xFF8D6B55))),
    ThemeOption("gold", "Золотая", listOf(Color(0xFFF3D78B), Color(0xFFB88A35))),
    ThemeOption("luxury", "Люкс", listOf(Color(0xFFE8D6B8), Color(0xFF92734B))),
    ThemeOption("peach", "Персиковая", listOf(Color(0xFFFFD2B8), Color(0xFFE99578))),
    ThemeOption("red", "Красная", listOf(Color(0xFFFFB6B6), Color(0xFFBE555D))),
    ThemeOption("lv", "LV", listOf(Color(0xFFD9C29A), Color(0xFF7E6240))),
    ThemeOption("system", "Как в системе", listOf(Color(0xFFB9C7D8), Color(0xFF7D879B)))
)

private data class LanguageOption(val key: String, val title: String) 
private val languageOptions = listOf(
    LanguageOption("ru", "Русский"),
    LanguageOption("en", "English"),
    LanguageOption("az", "Azərbaycan dili")
)

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    onBack: () -> Unit,
    onThemeChanged: (String) -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    val dark = state.selectedTheme == "night"

    StudyWithLoveTheme(darkTheme = dark) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            if (dark) Color(0xFF191725) else Color(0xFFE8F4FF),
                            if (dark) Color(0xFF211D30) else Color(0xFFF0EBFF),
                            if (dark) Color(0xFF171521) else Color(0xFFF9F8FD)
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 18.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.White.copy(alpha = if (dark) 0.10f else 0.72f))
                            .clickable(onClick = onBack)
                            .padding(horizontal = 16.dp, vertical = 11.dp)
                    ) {
                        Text("‹", fontSize = 27.sp, color = MaterialTheme.colorScheme.onBackground)
                    }
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text(
                            "Настройки",
                            fontSize = 27.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            "Внешний вид приложения",
                            fontSize = 13.sp,
                            color = StudyLoveColors.MutedInk
                        )
                    }
                }

                StudyGlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("ТЕМА ПРИЛОЖЕНИЯ", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = StudyLoveColors.MutedInk)
                        Text("Выбери настроение своего Study with Love", fontSize = 14.sp, color = StudyLoveColors.Ink)
                        Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                            themeOptions.chunked(2).forEach { pair ->
                                Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                                    pair.forEach { option ->
                                        ThemeChoice(
                                            option = option,
                                            selected = state.selectedTheme == option.key,
                                            modifier = Modifier.weight(1f),
                                            onClick = {
                                                viewModel.selectTheme(option.key)
                                                onThemeChanged(option.key)
                                            }
                                        )
                                    }
                                    if (pair.size == 1) Spacer(Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }

                StudyGlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("ЯЗЫК ПРИЛОЖЕНИЯ", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = StudyLoveColors.MutedInk)
                        Text("Язык сохраняется в общих настройках приложения.", fontSize = 13.sp, color = StudyLoveColors.MutedInk)
                        languageOptions.forEach { option ->
                            val selected = state.selectedLanguage == option.key
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(
                                        if (selected) StudyLoveColors.Lavender.copy(alpha = 0.16f)
                                        else Color.White.copy(alpha = 0.42f)
                                    )
                                    .border(
                                        1.dp,
                                        if (selected) StudyLoveColors.Lavender.copy(alpha = 0.75f)
                                        else Color.White.copy(alpha = 0.70f),
                                        RoundedCornerShape(16.dp)
                                    )
                                    .clickable { viewModel.selectLanguage(option.key) }
                                    .padding(horizontal = 14.dp, vertical = 13.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(option.title, modifier = Modifier.weight(1f), color = StudyLoveColors.Ink, fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal)
                                if (selected) Text("✓", color = StudyLoveColors.DeepLavender, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                Text(
                    "Новый экран работает поверх прежних настроек и использует те же сохранённые значения.",
                    fontSize = 12.sp,
                    color = StudyLoveColors.MutedInk,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
                Spacer(Modifier.height(18.dp))
            }
        }
    }
}

@Composable
private fun ThemeChoice(
    option: ThemeOption,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(15.dp)
    Row(
        modifier = modifier
            .clip(shape)
            .background(Color.White.copy(alpha = if (selected) 0.78f else 0.48f))
            .border(
                width = if (selected) 1.6.dp else 1.dp,
                color = if (selected) StudyLoveColors.DeepLavender else Color.White.copy(alpha = 0.8f),
                shape = shape
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 9.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .width(29.dp)
                .height(29.dp)
                .clip(RoundedCornerShape(9.dp))
                .background(Brush.linearGradient(option.colors))
        )
        Spacer(Modifier.width(9.dp))
        Text(
            option.title,
            modifier = Modifier.weight(1f),
            color = StudyLoveColors.Ink,
            fontSize = 12.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
        )
        if (selected) Text("✓", color = StudyLoveColors.DeepLavender, fontWeight = FontWeight.Bold)
    }
}

/** Kotlin bridge keeps Compose's composable lambda out of the legacy Java Activity. */
fun ComposeView.setSettingsContent(
    viewModel: SettingsViewModel,
    onBack: Runnable,
    onThemeChanged: Consumer<String>
) {
    setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
    setContent {
        SettingsScreen(
            viewModel = viewModel,
            onBack = { onBack.run() },
            onThemeChanged = { theme -> onThemeChanged.accept(theme) }
        )
    }
}
