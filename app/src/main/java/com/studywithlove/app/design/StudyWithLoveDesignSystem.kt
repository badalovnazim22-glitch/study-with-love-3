package com.studywithlove.app.design

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Shared visual tokens for the gradual Study with Love Compose migration.
 * Existing Java screens remain the source of truth until each screen is migrated.
 */
object StudyLoveColors {
    val Ink = Color(0xFF302B45)
    val MutedInk = Color(0xFF77718C)
    val Lavender = Color(0xFF8E7BD0)
    val DeepLavender = Color(0xFF6754A8)
    val Sky = Color(0xFF9CCDF2)
    val PaleBlue = Color(0xFFE8F4FF)
    val PaleLilac = Color(0xFFF0EBFF)
    val GlassWhite = Color(0xCCFFFFFF)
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
    primary = Color(0xFFC2B4FF),
    secondary = Color(0xFF9CCDF2),
    background = Color(0xFF191725),
    surface = Color(0xFF292538),
    onPrimary = Color(0xFF29213F),
    onBackground = Color(0xFFF4F0FF),
    onSurface = Color(0xFFF4F0FF)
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

/** A reusable translucent card surface with layered pastel gradients and glass highlights. */
@Composable
fun StudyGlassCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val shape = RoundedCornerShape(26.dp)
    Box(
        modifier = modifier
            .shadow(12.dp, shape, ambientColor = StudyLoveColors.Lavender.copy(alpha = 0.12f))
            .clip(shape)
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.94f),
                        StudyLoveColors.PaleBlue.copy(alpha = 0.78f),
                        StudyLoveColors.PaleLilac.copy(alpha = 0.88f)
                    )
                )
            )
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    listOf(Color.White.copy(alpha = 0.98f), Color.White.copy(alpha = 0.42f))
                ),
                shape = shape
            )
            .padding(18.dp)
    ) {
        content()
    }
}

/** Gradient action used by migrated screens; does not depend on Material default button styling. */
@Composable
fun StudyGradientAction(
    title: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(20.dp)
    Surface(
        onClick = onClick,
        modifier = modifier
            .shadow(8.dp, shape, ambientColor = StudyLoveColors.Lavender.copy(alpha = 0.22f))
            .clip(shape)
            .background(
                Brush.horizontalGradient(
                    listOf(StudyLoveColors.Lavender, StudyLoveColors.DeepLavender)
                )
            ),
        color = Color.Transparent,
        contentColor = Color.White,
        shape = shape
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 22.dp, vertical = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(title, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
        }
    }
}

/** Lightweight design-system preview screen; it is not connected to production navigation yet. */
@Composable
fun StudyLoveDesignPreview() {
    StudyWithLoveTheme {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFFE8F4FF), Color(0xFFF2EDFF), Color(0xFFF9F7FF))
                    )
                )
                .padding(20.dp),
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
            StudyGlassCard(modifier = Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Твой прогресс", color = StudyLoveColors.MutedInk, fontSize = 13.sp)
                        Spacer(Modifier.height(6.dp))
                        Text("7 дней подряд", color = StudyLoveColors.Ink, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                    }
                    Text("✦", color = StudyLoveColors.DeepLavender, fontSize = 34.sp)
                }
            }
            StudyGradientAction(
                title = "Продолжить обучение",
                modifier = Modifier.fillMaxWidth(),
                onClick = {}
            )
        }
    }
}
