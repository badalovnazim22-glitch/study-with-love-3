package com.studywithlove.app.design

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazeState

/**
 * Lightweight glass surface.
 *
 * Haze is intentionally not applied here: on a pale, low-detail backdrop its
 * blur produced a grey veil. The translucent layered gradients preserve the
 * background, a clean top reflection and a soft lilac edge instead.
 */
@Suppress("UNUSED_PARAMETER")
@Composable
fun StudyGlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(26.dp),
    blurRadius: Float = 4f,
    darkTheme: Boolean = false,
    contentPadding: PaddingValues = PaddingValues(18.dp),
    hazeState: HazeState,
    content: @Composable () -> Unit
) {
    val surface = if (darkTheme) Color(0xB3262235) else Color(0x66FFFFFF)
    val topReflection = if (darkTheme) Color(0x35FFFFFF) else Color(0xD9FFFFFF)
    val midReflection = if (darkTheme) Color(0x14D8CCFF) else Color(0x55FFFFFF)
    val lowerTint = if (darkTheme) Color(0x303D345A) else Color(0x1CB8A8F0)
    val strokeTop = if (darkTheme) Color(0x55FFFFFF) else Color(0xDFFFFFFF)
    val strokeBottom = if (darkTheme) Color(0x1FFFFFFF) else Color(0x66FFFFFF)

    Box(
        modifier = modifier
            .shadow(
                elevation = 12.dp,
                shape = shape,
                ambientColor = StudyLoveColors.Lavender.copy(alpha = 0.13f),
                spotColor = StudyLoveColors.DeepLavender.copy(alpha = 0.10f)
            )
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    colorStops = arrayOf(
                        0.0f to topReflection,
                        0.20f to midReflection,
                        0.62f to surface,
                        1.0f to lowerTint
                    )
                )
            )
            .border(
                width = 0.9.dp,
                brush = Brush.verticalGradient(
                    colors = listOf(strokeTop, strokeBottom)
                ),
                shape = shape
            )
    ) {
        Box(Modifier.padding(contentPadding)) {
            content()
        }
    }
}
