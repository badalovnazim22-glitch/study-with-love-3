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
 * Shared matte-glass surface for Compose screens.
 *
 * The light surface stays predominantly white for readable content. Haze is
 * optional and only adds backdrop blur; it must not be used as a substitute
 * for the opaque-enough surface that keeps text legible.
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
    val surface = if (darkTheme) Color(0xD9262435) else Color(0xB3FFFFFF)
    val topReflection = if (darkTheme) Color(0x24FFFFFF) else Color(0xDFFFFFFF)
    val middleSurface = if (darkTheme) Color(0xD4262435) else Color(0xC9FFFFFF)
    val lowerSurface = if (darkTheme) Color(0xD0262435) else Color(0xB8FFFFFF)

    val borderTop = if (darkTheme) Color(0x42FFFFFF) else Color(0xF2FFFFFF)
    val borderBottom = if (darkTheme) Color(0x24FFFFFF) else Color(0xFFDCD6EA)

    val hazeModifier = if (enableHaze) {
        Modifier.hazeEffect(
            state = hazeState,
            style = HazeStyle(
                backgroundColor = if (darkTheme) Color(0xFF242034) else Color(0xFFF9F7FC),
                blurRadius = blurRadius.dp,
                tint = HazeTint(
                    if (darkTheme) Color(0xFFB9A8FF).copy(alpha = 0.10f)
                    else Color.White.copy(alpha = 0.08f)
                )
            )
        )
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .shadow(
                elevation = 12.dp,
                shape = shape,
                ambientColor = StudyLoveColors.Lavender.copy(alpha = 0.10f),
                spotColor = StudyLoveColors.DeepLavender.copy(alpha = 0.08f)
            )
            .clip(shape)
            .then(hazeModifier)
            .background(
                Brush.verticalGradient(
                    colorStops = arrayOf(
                        0.0f to topReflection,
                        0.18f to middleSurface,
                        0.58f to surface,
                        1.0f to lowerSurface
                    )
                )
            )
            .border(
                width = 0.9.dp,
                brush = Brush.verticalGradient(
                    colors = listOf(borderTop, borderBottom)
                ),
                shape = shape
            )
    ) {
        Box(Modifier.padding(contentPadding)) {
            content()
        }
    }
}
