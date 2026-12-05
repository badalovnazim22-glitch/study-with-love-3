package com.studywithlove.app.design

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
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
 * The light surface uses a clearer translucent white layer so ambient colors
 * remain visible through the card, while the bright upper reflection and soft
 * border preserve contrast and keep text readable.
 */
@Composable
fun StudyGlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(26.dp),
    blurRadius: Float = 26f,
    darkTheme: Boolean = false,
    contentPadding: PaddingValues = PaddingValues(18.dp),
    hazeState: HazeState,
    enableHaze: Boolean = false,
    content: @Composable () -> Unit
) {
    // Read the active Material palette so the same glass treatment follows
    // every app theme instead of being hard-coded to only light/dark colors.
    val palette = MaterialTheme.colorScheme
    val paletteSurface = palette.surface
    val paletteAccent = palette.primary
    val surface = if (darkTheme) {
        paletteSurface.copy(alpha = 0.84f)
    } else {
        paletteSurface.copy(alpha = 0.54f)
    }
    val topReflection = if (darkTheme) {
        Color.White.copy(alpha = 0.20f)
    } else {
        Color.White.copy(alpha = 0.78f)
    }
    val middleSurface = if (darkTheme) {
        paletteSurface.copy(alpha = 0.82f)
    } else {
        paletteSurface.copy(alpha = 0.62f)
    }
    val lowerSurface = if (darkTheme) {
        paletteSurface.copy(alpha = 0.80f)
    } else {
        paletteSurface.copy(alpha = 0.58f)
    }

    val borderTop = Color.White.copy(alpha = if (darkTheme) 0.28f else 0.86f)
    val borderBottom = paletteAccent.copy(alpha = if (darkTheme) 0.22f else 0.24f)

    val hazeModifier = if (enableHaze) {
        Modifier.hazeEffect(
            state = hazeState,
            style = HazeStyle(
                backgroundColor = if (darkTheme) Color(0xFF242034) else Color(0xFFF9F7FC),
                blurRadius = blurRadius.dp,
                tint = HazeTint(
                    if (darkTheme) Color(0xFFB9A8FF).copy(alpha = 0.10f)
                    else Color.White.copy(alpha = 0.07f)
                )
            )
        )
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .shadow(
                elevation = 7.dp,
                shape = shape,
                ambientColor = StudyLoveColors.Lavender.copy(alpha = 0.08f),
                spotColor = StudyLoveColors.DeepLavender.copy(alpha = 0.06f)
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
                width = 0.8.dp,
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
