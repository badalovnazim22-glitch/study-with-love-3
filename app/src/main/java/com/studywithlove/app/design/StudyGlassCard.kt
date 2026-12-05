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
    surfaceTint: Color? = null,
    accentTint: Color? = null,
    borderTint: Color? = null,
    content: @Composable () -> Unit
) {
    // Read the active Material palette so the same glass treatment follows
    // every app theme instead of being hard-coded to only light/dark colors.
    val palette = MaterialTheme.colorScheme
    val paletteSurface = surfaceTint ?: palette.surface
    val paletteAccent = accentTint ?: palette.primary
    val paletteBorder = borderTint ?: palette.outlineVariant
    val surface = if (darkTheme) {
        StudyPremiumDark.Surface.copy(alpha = 0.96f)
    } else {
        paletteSurface.copy(alpha = 0.68f)
    }
    val topReflection = if (darkTheme) {
        paletteAccent.copy(alpha = 0.12f)
    } else {
        Color.White.copy(alpha = 0.78f)
    }
    val middleSurface = if (darkTheme) {
        StudyPremiumDark.SurfaceElevated.copy(alpha = 0.94f)
    } else {
        paletteSurface.copy(alpha = 0.74f)
    }
    val lowerSurface = if (darkTheme) {
        StudyPremiumDark.Surface.copy(alpha = 0.98f)
    } else {
        paletteSurface.copy(alpha = 0.70f)
    }

    val borderTop = if (darkTheme) {
        StudyPremiumDark.Accent.copy(alpha = 0.24f)
    } else {
        Color.White.copy(alpha = 0.86f)
    }
    val borderBottom = paletteBorder.copy(alpha = if (darkTheme) 0.62f else 0.72f)

    val hazeModifier = if (enableHaze) {
        Modifier.hazeEffect(
            state = hazeState,
            style = HazeStyle(
                backgroundColor = if (darkTheme) paletteSurface else Color(0xFFF3F0FA),
                blurRadius = blurRadius.dp,
                tint = HazeTint(
                    paletteAccent.copy(alpha = if (darkTheme) 0.10f else 0.07f)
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
