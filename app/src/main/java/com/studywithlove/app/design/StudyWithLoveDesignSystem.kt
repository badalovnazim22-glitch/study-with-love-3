package com.studywithlove.app.design

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource

/**
 * Shared visual tokens for the gradual Study with Love Compose migration.
 * Legacy Java screens remain unchanged until they are migrated individually.
 */
object StudyLoveColors {
    val Ink = Color(0xFF302B45)
    val MutedInk = Color(0xFF68627A)
    val Lavender = Color(0xFF8E7BD0)
    val DeepLavender = Color(0xFF6754A8)
    val Sky = Color(0xFF9CCDF2)
    val PaleBlue = Color(0xFFE8F4FF)
    val PaleLilac = Color(0xFFF0EBFF)
    val GlassWhite = Color(0xB3FFFFFF)
    val GlassStroke = Color(0xE6FFFFFF)
    val Success = Color(0xFF39866B)
}

private val StudyLoveLightScheme = lightColorScheme(
    primary = StudyLoveColors.DeepLavender,
    secondary = StudyLoveColors.Sky,
    background = Color(0xFFF7F7FD),
    surface = Color(0xFFFFFFFF),
    onPrimary = Color.White,
    onBackground = StudyLoveColors.Ink,
    onSurface = StudyLoveColors.Ink
)

private val StudyLoveDarkScheme = darkColorScheme(
    primary = StudyPremiumDark.Accent,
    secondary = StudyPremiumDark.AccentBlue,
    background = StudyPremiumDark.Background,
    surface = StudyPremiumDark.Surface,
    onPrimary = StudyPremiumDark.Background,
    onBackground = StudyPremiumDark.TextPrimary,
    onSurface = StudyPremiumDark.TextPrimary,
    surfaceVariant = StudyPremiumDark.SurfaceElevated,
    onSurfaceVariant = StudyPremiumDark.TextSecondary,
    outline = StudyPremiumDark.Border
)

@Composable
fun StudyWithLoveTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) StudyLoveDarkScheme else StudyLoveLightScheme,
        content = content
    )
}

/** Primary gradient action with a restrained press animation and soft elevation. */
@Composable
fun StudyGradientAction(
    title: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(18.dp)
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val elevation by animateDpAsState(
        targetValue = if (pressed) 2.dp else 8.dp,
        label = "studyActionElevation"
    )
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.985f else 1f,
        label = "studyActionScale"
    )

    Surface(
        onClick = onClick,
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .shadow(
                elevation = elevation,
                shape = shape,
                ambientColor = StudyLoveColors.Lavender.copy(alpha = 0.18f)
            )
            .clip(shape),
        interactionSource = interactionSource,
        color = Color.Transparent,
        contentColor = Color.White,
        shape = shape
    ) {
        Box(
            modifier = Modifier
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            Color(0xFF9A88DC),
                            StudyLoveColors.DeepLavender
                        )
                    )
                )
                .padding(horizontal = 22.dp, vertical = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(title, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
        }
    }
}

/** Secondary matte-glass action for less prominent actions. */
@Composable
fun StudyGlassAction(
    title: String,
    modifier: Modifier = Modifier,
    darkTheme: Boolean = false,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(16.dp)
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.985f else 1f,
        label = "studyGlassActionScale"
    )

    Surface(
        onClick = onClick,
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
        interactionSource = interactionSource,
        shape = shape,
        color = if (darkTheme) StudyPremiumDark.SurfaceElevated else Color(0xDFFFFFFF),
        contentColor = if (darkTheme) StudyPremiumDark.TextPrimary else StudyLoveColors.Ink,
        shadowElevation = if (pressed) 1.dp else 3.dp,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (darkTheme) StudyPremiumDark.Border else Color(0xFFDCD6EA)
        )
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 13.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
        }
    }
}

/** Lightweight design-system preview; not connected to production navigation. */
@Composable
fun StudyLoveDesignPreview() {
    StudyWithLoveTheme {
        val hazeState = remember { HazeState() }
        Box(Modifier.fillMaxWidth()) {
            Box(
                Modifier
                    .matchParentSize()
                    .hazeSource(hazeState)
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color(0xFFEAF3FF),
                                Color(0xFFF0EDFA),
                                Color(0xFFF8F7FC)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier.fillMaxWidth().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Study with Love",
                    color = StudyLoveColors.Ink,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Учись в своём ритме",
                    color = StudyLoveColors.MutedInk,
                    fontSize = 14.sp
                )
                StudyGlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    hazeState = hazeState,
                    enableHaze = true
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "Твой прогресс",
                                color = StudyLoveColors.MutedInk,
                                fontSize = 13.sp
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                "7 дней подряд",
                                color = StudyLoveColors.Ink,
                                fontSize = 21.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text("✦", color = StudyLoveColors.DeepLavender, fontSize = 34.sp)
                    }
                }
                StudyGradientAction(
                    title = "Продолжить обучение",
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {}
                )
                StudyGlassAction(
                    title = "Посмотреть статистику",
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {}
                )
            }
        }
    }
}
