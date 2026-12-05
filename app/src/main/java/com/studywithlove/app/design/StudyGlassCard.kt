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
import dev.chrisbanes.haze.HazeStyle
import dev.chrisbanes.haze.HazeTint
import dev.chrisbanes.haze.hazeEffect

/**
 * Shared glass surface.
 *
 * Haze is opt-in: the home dashboard enables real backdrop blur, while screens
 * such as Settings keep the lightweight translucent fallback by default.
 */
@Composable
fun StudyGlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(26.dp),
    blurRadius: Float = 14f,
    darkTheme: Boolean = false,
    contentPadding: PaddingValues = PaddingValues(18.dp),
    hazeState: HazeState,
    enableHaze: Boolean = false,
    content: @Composable () -> Unit
) {
    val surface = if (darkTheme) Color(0xA8262235) else Color(0xB8FFFFFF)
    val topReflection = if (darkTheme) Color(0x30FFFFFF) else Color.White.copy(alpha = 0.48f)
    val midReflection = if (darkTheme) Color(0x28D8CCFF) else Color(0xFFFFE5EF).copy(alpha = 0.34f)
    val lowerTint = if (darkTheme) Color(0x303D345A) else Color(0x70E7DDF4)
    val strokeTop = if (darkTheme) Color(0x33FFFFFF) else Color(0xFFEAE6F1)
    val strokeBottom = if (darkTheme) Color(0x18FFFFFF) else Color(0xFFE3DEEC)

    val hazeModifier = if (enableHaze) {
        Modifier.hazeEffect(
            state = hazeState,
            style = HazeStyle(
                backgroundColor = if (darkTheme) {
                    Color(0xFF242034).copy(alpha = 0.14f)
                } else {
                    Color(0xFFFFF7FC).copy(alpha = 0.18f)
                },
                blurRadius = blurRadius.dp,
                tint = HazeTint(
                    if (darkTheme) {
                        Color(0xFFB9A8FF).copy(alpha = 0.16f)
                    } else {
                        Color(0xFFFFF4FA).copy(alpha = 0.22f)
                    }
                )
            )
        )
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .shadow(
                elevation = 16.dp,
                shape = shape,
                ambientColor = StudyLoveColors.Lavender.copy(alpha = 0.16f),
                spotColor = StudyLoveColors.DeepLavender.copy(alpha = 0.13f)
            )
            .clip(shape)
            .then(hazeModifier)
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
                width = 0.85.dp,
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
