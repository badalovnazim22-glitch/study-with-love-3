package com.studywithlove.app.presentation.home

import android.graphics.Bitmap
import android.view.View
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource
import com.studywithlove.app.design.StudyGlassCard
import com.studywithlove.app.design.StudyPremiumDark
import com.studywithlove.app.design.StudyLoveColors
import java.util.function.IntConsumer

/**
 * The complete scrollable home content. MainActivity keeps ownership of navigation,
 * preferences, study calculations and reminder scheduling; Compose owns every
 * visible home section above the Java bottom navigation.
 */
@Composable
fun HomeScreen(
    greetingTitle: String,
    subtitle: String,
    overallPercent: Int,
    completedTopics: Int,
    totalTopics: Int,
    weeklyDoneMinutes: Int,
    weeklyGoalMinutes: Int,
    streak: Int,
    lessonsDone: Int,
    personalRecord: Int,
    reminderSummary: String,
    selectedMoodEmoji: String,
    homeBlockOrder: String,
    featureIcons: List<View>,
    featureActions: List<Runnable>,
    darkTheme: Boolean,
    glassSurfaceColor: Int,
    glassAccentColor: Int,
    glassBorderColor: Int,
    glassBackgroundColor: Int,
    glassSoftColor: Int,
    showProgressCard: Boolean,
    showWeeklyGoalCard: Boolean,
    showMoodCard: Boolean,
    showStats: Boolean,
    showAiCard: Boolean,
    showQuickAccess: Boolean,
    showReminders: Boolean,
    backgroundBitmap: Bitmap?,
    onProgressClick: () -> Unit,
    onWeeklyGoalClick: () -> Unit,
    onMoodSelected: (Int) -> Unit,
    onAiClick: () -> Unit,
    onReminderClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    val hazeState = remember { HazeState() }
    val progress = overallPercent.coerceIn(0, 100)
    val weeklyProgress = if (weeklyGoalMinutes <= 0) 0 else {
        (weeklyDoneMinutes.coerceAtLeast(0) * 100 / weeklyGoalMinutes).coerceIn(0, 100)
    }
    val weeklyRemaining = (weeklyGoalMinutes - weeklyDoneMinutes).coerceAtLeast(0)
    val weeklyMessage = if (weeklyRemaining == 0) {
        "Цель недели выполнена — отличная работа! ♡"
    } else {
        "Осталось $weeklyRemaining минут до недельной цели"
    }
    val ink = if (darkTheme) StudyPremiumDark.TextPrimary else StudyLoveColors.Ink
    val muted = if (darkTheme) StudyPremiumDark.TextSecondary else StudyLoveColors.MutedInk
    val accent = if (darkTheme) StudyPremiumDark.Accent else StudyLoveColors.DeepLavender
    val track = if (darkTheme) Color(0xFF393448) else Color(0xFFE2DDED)
    val glassSurface = Color(glassSurfaceColor)
    val glassAccent = Color(glassAccentColor)
    val glassBorder = Color(glassBorderColor)
    val glassBackground = Color(glassBackgroundColor)
    val glassSoft = Color(glassSoftColor)
    val orderedBlocks = remember(homeBlockOrder) {
        val defaults = listOf("mood", "stats", "weekly", "ai", "emotions", "planner", "reminders")
        val requested = homeBlockOrder.split(",").map { it.trim() }.filter { it in defaults }.distinct()
        requested + defaults.filterNot { it in requested }
    }

    Box(Modifier.fillMaxWidth()) {
        // One shared backdrop source spans the complete Compose home surface.
        Box(
            Modifier
                .matchParentSize()
                .hazeSource(hazeState)
        ) {
            if (backgroundBitmap != null) {
                Image(
                    bitmap = backgroundBitmap.asImageBitmap(),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    Modifier.fillMaxSize().background(
                        if (darkTheme) StudyPremiumDark.Background.copy(alpha = 0.82f) else Color(0x44FFFFFF)
                    )
                )
            } else {
                Box(
                    Modifier.fillMaxSize().background(
                        Brush.verticalGradient(
                            listOf(
                                if (darkTheme) glassBackground else glassBackground,
                                if (darkTheme) glassSoft else glassSoft,
                                if (darkTheme) glassBackground else glassBackground
                            )
                        )
                    )
                )
            }
            if (!darkTheme) {
                // A very soft lavender veil gives Haze a defined, clean backdrop
                // without turning the light surface gray or muddy.
                Box(
                    Modifier.fillMaxSize().background(Color(0x14EAE3FA))
                )
            }
            Box(
                Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 18.dp, end = 12.dp)
                    .size(150.dp)
                    .background(
                        Brush.radialGradient(
                            listOf(
                                glassAccent.copy(alpha = if (darkTheme) 0.16f else 0.11f),
                                Color.Transparent
                            )
                        ),
                        CircleShape
                    )
            )
            // Broad ambient color fields make the backdrop visibly refract through
            // the translucent cards instead of blurring an almost-flat white fill.
            Box(
                Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 110.dp, y = 210.dp)
                    .size(350.dp)
                    .background(
                        Brush.radialGradient(
                            listOf(
                                glassAccent.copy(alpha = if (darkTheme) 0.18f else 0.28f),
                                glassAccent.copy(alpha = if (darkTheme) 0.07f else 0.12f),
                                Color.Transparent
                            )
                        ),
                        CircleShape
                    )
            )
            Box(
                Modifier
                    .align(Alignment.CenterStart)
                    .offset(x = (-145).dp, y = 250.dp)
                    .size(370.dp)
                    .background(
                        Brush.radialGradient(
                            listOf(
                                glassAccent.copy(alpha = if (darkTheme) 0.14f else 0.22f),
                                glassAccent.copy(alpha = if (darkTheme) 0.06f else 0.10f),
                                Color.Transparent
                            )
                        ),
                        CircleShape
                    )
            )
            Box(
                Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = 125.dp, y = (-75).dp)
                    .size(340.dp)
                    .background(
                        Brush.radialGradient(
                            listOf(
                                glassAccent.copy(alpha = if (darkTheme) 0.16f else 0.24f),
                                glassAccent.copy(alpha = if (darkTheme) 0.06f else 0.10f),
                                Color.Transparent
                            )
                        ),
                        CircleShape
                    )
            )
        }

        Column(
            Modifier.fillMaxWidth().padding(horizontal = 0.dp, vertical = 4.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("✿", color = accent, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(7.dp))
                Text(
                    "STUDY WITH LOVE",
                    color = accent,
                    fontSize = 10.sp,
                    letterSpacing = 1.6.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                if (selectedMoodEmoji.isNotEmpty()) {
                    Text(selectedMoodEmoji, fontSize = 19.sp, modifier = Modifier.padding(end = 8.dp))
                }
                Box(
                    Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onSettingsClick),
                    contentAlignment = Alignment.Center
                ) {
                    Text("⚙", color = accent, fontSize = 21.sp)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 1.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(17.dp))
                        .background(
                            Brush.linearGradient(
                                if (darkTheme) listOf(Color(0xFF39304F), Color(0xFF211F30))
                                else listOf(Color(0xFFEAF3FF), Color(0xFFF0EAFE))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🦋", fontSize = 26.sp)
                }
                Spacer(Modifier.width(11.dp))
                Text(
                    greetingTitle,
                    color = ink,
                    fontSize = 19.sp,
                    lineHeight = 24.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
            }
            Text(
                subtitle,
                color = muted,
                fontSize = 12.sp,
                lineHeight = 17.sp,
                modifier = Modifier.fillMaxWidth().padding(start = 2.dp, end = 2.dp)
            )

            if (showProgressCard) {
                StudyGlassCard(
                    modifier = Modifier.fillMaxWidth().clickable(onClick = onProgressClick),
                    darkTheme = darkTheme,
                    surfaceTint = glassSurface,
                    accentTint = glassAccent,
                    borderTint = glassBorder,
                    hazeState = hazeState,
                    enableHaze = true,
                    contentPadding = PaddingValues(17.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                        Text("ТВОЙ ПРОГРЕСС", color = accent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Text("Учебный план", color = ink, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "$completedTopics из $totalTopics тем завершено",
                                color = muted,
                                fontSize = 12.sp,
                                modifier = Modifier.weight(1f)
                            )
                            Text("$progress%", color = accent, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        }
                        ProgressTrack(progress, track, accent)
                        Text("Открыть учебный план  ›", color = accent, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }

            orderedBlocks.forEach { block ->
                when (block) {
                    "mood" -> if (showMoodCard) {
                        MoodCard(darkTheme, ink, muted, accent, glassSurface, glassAccent, glassBorder, hazeState, onMoodSelected)
                    }
                    "stats" -> if (showStats) {
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            val values = listOf(
                                Triple("🔥", streak, "дней подряд"),
                                Triple("📚", lessonsDone, "уроков"),
                                Triple("🏆", personalRecord, "личный рекорд")
                            )
                            values.forEachIndexed { index, (emoji, value, label) ->
                                StudyGlassCard(
                                    modifier = Modifier.weight(1f),
                                    darkTheme = darkTheme,
                                    surfaceTint = glassSurface,
                                    accentTint = glassAccent,
                                    borderTint = glassBorder,
                                    hazeState = hazeState,
                                    enableHaze = true,
                                    contentPadding = PaddingValues(horizontal = 5.dp, vertical = 10.dp)
                                ) {
                                    Column(
                                        Modifier.fillMaxWidth(),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(3.dp)
                                    ) {
                                        if (index == 0) {
                                            AnimatedStreakMascot()
                                        } else {
                                            Text(emoji, fontSize = 20.sp)
                                        }
                                        Text(value.toString(), color = ink, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                                        Text(
                                            label,
                                            color = muted,
                                            fontSize = 9.sp,
                                            lineHeight = 11.sp,
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }
                        }
                    }
                    "weekly" -> if (showWeeklyGoalCard) {
                        StudyGlassCard(
                            modifier = Modifier.fillMaxWidth().clickable(onClick = onWeeklyGoalClick),
                            darkTheme = darkTheme,
                            surfaceTint = glassSurface,
                            accentTint = glassAccent,
                            borderTint = glassBorder,
                            hazeState = hazeState,
                            enableHaze = true,
                            contentPadding = PaddingValues(16.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        "НЕДЕЛЬНАЯ ЦЕЛЬ",
                                        color = accent,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Text("$weeklyProgress%", color = accent, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                }
                                Text(
                                    "$weeklyDoneMinutes из $weeklyGoalMinutes минут",
                                    color = ink,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                ProgressTrack(weeklyProgress, track, accent)
                                Text(weeklyMessage, color = muted, fontSize = 11.sp)
                            }
                        }
                    }
                    "ai" -> if (showAiCard) {
                        StudyGlassCard(
                            modifier = Modifier.fillMaxWidth().clickable(onClick = onAiClick),
                            darkTheme = darkTheme,
                            surfaceTint = glassSurface,
                            accentTint = glassAccent,
                            borderTint = glassBorder,
                            hazeState = hazeState,
                            enableHaze = true,
                            contentPadding = PaddingValues(horizontal = 13.dp, vertical = 9.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("✧", color = accent, fontSize = 29.sp)
                                Spacer(Modifier.width(10.dp))
                                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text("Есть вопросы по теме?", color = ink, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                    Text("Спроси ИИ-помощника", color = muted, fontSize = 11.sp)
                                }
                                Text("🤖", fontSize = 35.sp)
                                Text("›", color = accent, fontSize = 25.sp)
                            }
                        }
                    }
                    "emotions" -> if (showQuickAccess) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                "БЫСТРЫЙ ДОСТУП",
                                color = muted,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.2.sp,
                                modifier = Modifier.padding(start = 3.dp)
                            )
                            val titles = listOf("Атмосфера", "Планер", "Награды", "Напарник", "Викторина")
                            featureIcons.take(5).chunked(2).forEachIndexed { rowIndex, rowIcons ->
                                Row(
                                    Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(9.dp)
                                ) {
                                    rowIcons.forEachIndexed { columnIndex, iconView ->
                                        val index = rowIndex * 2 + columnIndex
                                        val interactionSource = remember(index) { MutableInteractionSource() }
                                        val pressed by interactionSource.collectIsPressedAsState()
                                        val pressScale by animateFloatAsState(
                                            targetValue = if (pressed) 0.95f else 1f,
                                            animationSpec = tween(durationMillis = 115),
                                            label = "quickAccessPress"
                                        )
                                        StudyGlassCard(
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(94.dp)
                                                .graphicsLayer {
                                                    scaleX = pressScale
                                                    scaleY = pressScale
                                                }
                                                .clickable(
                                                    interactionSource = interactionSource,
                                                    indication = null
                                                ) {
                                                    featureActions.getOrNull(index)?.run()
                                                },
                                            darkTheme = darkTheme,
                                            surfaceTint = glassSurface,
                                            accentTint = glassAccent,
                                            borderTint = glassBorder,
                                            hazeState = hazeState,
                                            enableHaze = true,
                                            shape = RoundedCornerShape(16.dp),
                                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 7.dp)
                                        ) {
                                            Row(
                                                Modifier.fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(9.dp)
                                            ) {
                                                AndroidView(
                                                    factory = { iconView },
                                                    modifier = Modifier.size(42.dp)
                                                )
                                                Text(
                                                    titles.getOrElse(index) { "Раздел" },
                                                    color = ink,
                                                    fontSize = 11.sp,
                                                    lineHeight = 13.sp,
                                                    fontWeight = FontWeight.SemiBold,
                                                    textAlign = TextAlign.Start,
                                                    maxLines = 2
                                                )
                                            }
                                        }
                                    }
                                    if (rowIcons.size == 1) {
                                        Spacer(Modifier.weight(1f))
                                    }
                                }
                            }
                        }
                    }
                    "reminders" -> if (showReminders) {
                        StudyGlassCard(
                            modifier = Modifier.fillMaxWidth().clickable(onClick = onReminderClick),
                            darkTheme = darkTheme,
                            surfaceTint = glassSurface,
                            accentTint = glassAccent,
                            borderTint = glassBorder,
                            hazeState = hazeState,
                            enableHaze = true,
                            contentPadding = PaddingValues(horizontal = 13.dp, vertical = 11.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Text("НАПОМИНАНИЯ", color = accent, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                    Text(reminderSummary, color = ink, fontSize = 12.sp, lineHeight = 16.sp)
                                }
                                Text("›", color = accent, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            Text(
                "Сделано с любовью ♡",
                color = muted,
                fontSize = 11.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(top = 2.dp, bottom = 5.dp)
            )
        }
    }
}

@Composable
private fun AnimatedStreakMascot() {
    val motion = rememberInfiniteTransition(label = "streakMascotMotion")
    val bob by motion.animateFloat(
        initialValue = -2.2f,
        targetValue = 2.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 620, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "streakMascotBob"
    )
    val tilt by motion.animateFloat(
        initialValue = -8f,
        targetValue = 8f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 820, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "streakMascotTilt"
    )
    val notes by motion.animateFloat(
        initialValue = 0.35f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 540),
            repeatMode = RepeatMode.Reverse
        ),
        label = "streakMascotNotes"
    )

    Box(Modifier.size(width = 42.dp, height = 34.dp)) {
        Text(
            "🔥",
            fontSize = 23.sp,
            modifier = Modifier
                .align(Alignment.Center)
                .graphicsLayer {
                    rotationZ = tilt
                    translationY = bob.dp.toPx()
                }
        )
        Text(
            "🎧",
            fontSize = 11.sp,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-1).dp)
        )
        Text(
            "♪",
            fontSize = 10.sp,
            color = Color(0xFFFFC857),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = (-1).dp, y = 1.dp)
                .graphicsLayer {
                    alpha = notes
                    translationY = -bob.dp.toPx()
                }
        )
        Text(
            "♫",
            fontSize = 9.sp,
            color = Color(0xFFFFC857),
            modifier = Modifier
                .align(Alignment.CenterStart)
                .offset(x = 1.dp, y = (-5).dp)
                .graphicsLayer { alpha = 1.05f - notes * 0.55f }
        )
    }
}

@Composable
private fun MoodCard(
    darkTheme: Boolean,
    ink: Color,
    muted: Color,
    accent: Color,
    glassSurface: Color,
    glassAccent: Color,
    glassBorder: Color,
    hazeState: HazeState,
    onMoodSelected: (Int) -> Unit
) {
    val faces = listOf("😴", "😌", "🙂", "😊", "⚡")
    val names = listOf("Усталость", "Спокойно", "Нормально", "Радостно", "Энергия")
    StudyGlassCard(
        modifier = Modifier.fillMaxWidth(),
        darkTheme = darkTheme,
        surfaceTint = glassSurface,
        accentTint = glassAccent,
        borderTint = glassBorder,
        hazeState = hazeState,
        enableHaze = true,
        contentPadding = PaddingValues(13.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text("КАК ТЫ СЕБЯ ЧУВСТВУЕШЬ?", color = accent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text("Выбери настроение — подскажу, с чего начать.", color = muted, fontSize = 11.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                faces.forEachIndexed { index, face ->
                    Column(
                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(13.dp))
                            .clickable { onMoodSelected(index) }
                            .padding(vertical = 5.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(face, fontSize = 23.sp)
                        Text(
                            names[index],
                            color = ink,
                            fontSize = 8.sp,
                            lineHeight = 10.sp,
                            textAlign = TextAlign.Center,
                            maxLines = 2
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ProgressTrack(progress: Int, track: Color, accent: Color) {
    Box(
        Modifier.fillMaxWidth().height(8.dp).clip(CircleShape).background(track)
    ) {
        Box(
            Modifier.fillMaxWidth(progress / 100f).height(8.dp).clip(CircleShape)
                .background(Brush.horizontalGradient(listOf(StudyLoveColors.Sky, accent)))
        )
    }
}

/** Java-friendly bridge. MainActivity keeps the Java bottom navigation and callbacks. */
fun ComposeView.setHomeContent(
    greetingTitle: String,
    subtitle: String,
    overallPercent: Int,
    completedTopics: Int,
    totalTopics: Int,
    weeklyDoneMinutes: Int,
    weeklyGoalMinutes: Int,
    streak: Int,
    lessonsDone: Int,
    personalRecord: Int,
    reminderSummary: String,
    selectedMoodEmoji: String,
    homeBlockOrder: String,
    featureIcons: List<View>,
    featureActions: List<Runnable>,
    darkTheme: Boolean,
    glassSurfaceColor: Int,
    glassAccentColor: Int,
    glassBorderColor: Int,
    glassBackgroundColor: Int,
    glassSoftColor: Int,
    showProgressCard: Boolean,
    showWeeklyGoalCard: Boolean,
    showMoodCard: Boolean,
    showStats: Boolean,
    showAiCard: Boolean,
    showQuickAccess: Boolean,
    showReminders: Boolean,
    backgroundBitmap: Bitmap?,
    onProgressClick: Runnable,
    onWeeklyGoalClick: Runnable,
    onMoodSelected: IntConsumer,
    onAiClick: Runnable,
    onReminderClick: Runnable,
    onSettingsClick: Runnable
) {
    setViewCompositionStrategy(
        ViewCompositionStrategy.DisposeOnDetachedFromWindowOrReleasedFromPool
    )
    setContent {
        HomeScreen(
            greetingTitle = greetingTitle,
            subtitle = subtitle,
            overallPercent = overallPercent,
            completedTopics = completedTopics,
            totalTopics = totalTopics,
            weeklyDoneMinutes = weeklyDoneMinutes,
            weeklyGoalMinutes = weeklyGoalMinutes,
            streak = streak,
            lessonsDone = lessonsDone,
            personalRecord = personalRecord,
            reminderSummary = reminderSummary,
            selectedMoodEmoji = selectedMoodEmoji,
            homeBlockOrder = homeBlockOrder,
            featureIcons = featureIcons,
            featureActions = featureActions,
            darkTheme = darkTheme,
            glassSurfaceColor = glassSurfaceColor,
            glassAccentColor = glassAccentColor,
            glassBorderColor = glassBorderColor,
            glassBackgroundColor = glassBackgroundColor,
            glassSoftColor = glassSoftColor,
            showProgressCard = showProgressCard,
            showWeeklyGoalCard = showWeeklyGoalCard,
            showMoodCard = showMoodCard,
            showStats = showStats,
            showAiCard = showAiCard,
            showQuickAccess = showQuickAccess,
            showReminders = showReminders,
            backgroundBitmap = backgroundBitmap,
            onProgressClick = { onProgressClick.run() },
            onWeeklyGoalClick = { onWeeklyGoalClick.run() },
            onMoodSelected = { onMoodSelected.accept(it) },
            onAiClick = { onAiClick.run() },
            onReminderClick = { onReminderClick.run() },
            onSettingsClick = { onSettingsClick.run() }
        )
    }
}
