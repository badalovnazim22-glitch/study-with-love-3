package com.studywithlove.app.presentation.home

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource
import com.studywithlove.app.design.StudyGlassCard
import com.studywithlove.app.design.StudyLoveColors

/**
 * Compose island for the two home dashboard cards.
 *
 * This composable owns only its decorative background and the progress/weekly-goal
 * cards. Business calculations and navigation remain in MainActivity.java and are
 * passed in as immutable values and callbacks.
 *
 * The parent Java ScrollView owns vertical scrolling; this composable deliberately
 * does not add a second verticalScroll container.
 */
@Composable
fun HomeScreen(
    overallPercent: Int,
    completedTopics: Int,
    totalTopics: Int,
    weeklyDoneMinutes: Int,
    weeklyGoalMinutes: Int,
    darkTheme: Boolean = false,
    onProgressClick: () -> Unit = {},
    onWeeklyGoalClick: () -> Unit = {},
    showProgressCard: Boolean = true,
    showWeeklyGoalCard: Boolean = true
) {
    val hazeState = remember { HazeState() }
    val progress = overallPercent.coerceIn(0, 100)
    val weeklyProgress = if (weeklyGoalMinutes <= 0) {
        0
    } else {
        (weeklyDoneMinutes.coerceAtLeast(0) * 100 / weeklyGoalMinutes).coerceIn(0, 100)
    }
    val ink = if (darkTheme) Color(0xFFF5F1FF) else Color(0xFF303047)
    val muted = if (darkTheme) Color(0xFFBDB5D0) else Color(0xFF77758D)
    val accent = if (darkTheme) Color(0xFFC2B4FF) else StudyLoveColors.DeepLavender
    val track = if (darkTheme) Color(0xFF514A66) else Color(0xFFDCD6EA)
    val weeklyRemaining = (weeklyGoalMinutes - weeklyDoneMinutes).coerceAtLeast(0)
    val weeklyMessage = if (weeklyRemaining == 0) {
        "Цель недели выполнена — отличная работа! ♡"
    } else {
        "Осталось $weeklyRemaining минут до недельной цели"
    }

    Box(Modifier.fillMaxWidth()) {
        // The gradient and decorative glows are the only Haze source.
        Box(
            Modifier
                .matchParentSize()
                .hazeSource(hazeState)
        ) {
            Box(
                Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                if (darkTheme) Color(0xFF191725) else Color(0xFFFFEAF2),
                                if (darkTheme) Color(0xFF211D30) else Color(0xFFFCE0EC),
                                if (darkTheme) Color(0xFF171521) else Color(0xFFECE2FF)
                            )
                        )
                    )
            )
            Box(
                Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 16.dp, end = 12.dp)
                    .width(170.dp)
                    .height(170.dp)
                    .background(
                        Brush.radialGradient(
                            listOf(
                                if (darkTheme) Color(0x885B4C83) else Color(0x99F06FA9),
                                Color.Transparent
                            )
                        ),
                        CircleShape
                    )
            )
            Box(
                Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 8.dp, bottom = 8.dp)
                    .width(190.dp)
                    .height(190.dp)
                    .background(
                        Brush.radialGradient(
                            listOf(
                                if (darkTheme) Color(0x774E426E) else Color(0x99FF9D79),
                                Color.Transparent
                            )
                        ),
                        CircleShape
                    )
            )
            Box(
                Modifier
                    .align(Alignment.Center)
                    .width(250.dp)
                    .height(250.dp)
                    .background(
                        Brush.radialGradient(
                            listOf(
                                if (darkTheme) Color(0x665B4C83) else Color(0x88A98BFF),
                                if (darkTheme) Color(0x225B4C83) else Color(0x44D9B8FF),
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
            if (showProgressCard) StudyGlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(
                        role = Role.Button,
                        onClick = onProgressClick
                    ),
                darkTheme = darkTheme,
                hazeState = hazeState,
                enableHaze = true,
                contentPadding = androidx.compose.foundation.layout.PaddingValues(17.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                    Text(
                        "ТВОЙ ПРОГРЕСС",
                        color = accent,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Учебный план",
                        color = ink,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            "$completedTopics из $totalTopics тем завершено",
                            color = muted,
                            fontSize = 12.sp,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            "$progress%",
                            color = accent,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    ProgressTrack(progress = progress, track = track, accent = accent)
                    Text(
                        "Открыть учебный план  ›",
                        color = accent,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            if (showWeeklyGoalCard) StudyGlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(
                        role = Role.Button,
                        onClick = onWeeklyGoalClick
                    ),
                darkTheme = darkTheme,
                hazeState = hazeState,
                enableHaze = true,
                contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp)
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
                        Text(
                            "$weeklyProgress%",
                            color = accent,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        "$weeklyDoneMinutes из $weeklyGoalMinutes минут",
                        color = ink,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    ProgressTrack(progress = weeklyProgress, track = track, accent = accent)
                    Text(
                        weeklyMessage,
                        color = muted,
                        fontSize = 11.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun ProgressTrack(
    progress: Int,
    track: Color,
    accent: Color
) {
    Box(
        Modifier
            .fillMaxWidth()
            .height(8.dp)
            .clip(CircleShape)
            .background(track)
    ) {
        Box(
            Modifier
                .fillMaxWidth(progress / 100f)
                .height(8.dp)
                .clip(CircleShape)
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            StudyLoveColors.Sky,
                            accent
                        )
                    )
                )
        )
    }
}


/**
 * Java-friendly bridge. The Activity owns navigation and business logic;
 * this ComposeView disposes its composition when the old home view is detached.
 */
fun ComposeView.setHomeContent(
    overallPercent: Int,
    completedTopics: Int,
    totalTopics: Int,
    weeklyDoneMinutes: Int,
    weeklyGoalMinutes: Int,
    darkTheme: Boolean,
    showProgressCard: Boolean,
    showWeeklyGoalCard: Boolean,
    onProgressClick: Runnable,
    onWeeklyGoalClick: Runnable
) {
    setViewCompositionStrategy(
        ViewCompositionStrategy.DisposeOnDetachedFromWindowOrReleasedFromPool
    )
    setContent {
        HomeScreen(
            overallPercent = overallPercent,
            completedTopics = completedTopics,
            totalTopics = totalTopics,
            weeklyDoneMinutes = weeklyDoneMinutes,
            weeklyGoalMinutes = weeklyGoalMinutes,
            darkTheme = darkTheme,
            onProgressClick = { onProgressClick.run() },
            onWeeklyGoalClick = { onWeeklyGoalClick.run() },
            showProgressCard = showProgressCard,
            showWeeklyGoalCard = showWeeklyGoalCard
        )
    }
}
