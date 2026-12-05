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
import dev.chrisbanes.haze.hazeEffect

/**
 * Frosted-glass surface backed by Haze.
 *
 * The background must be marked with hazeSource using the same HazeState.
 * Android 12+ gets real backdrop blur; older Android versions use Haze's
 * translucent fallback instead of a platform blur.
 */
@Composable
fun StudyGlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(26.dp),
    blurRadius: Float = 18f,
    darkTheme: Boolean = false,
    contentPadding: PaddingValues = PaddingValues(18.dp),
    hazeState: HazeState? = null,
    content: @Composable () -> Unit
) {
    val fallback = if (darkTheme) Color(0xA62B263B) else Color(0x997F9DBB)
    val tint = if (darkTheme) Color(0x442A2440) else Color(0x44DDEBFF)
    val highlight = if (darkTheme) Color(0x44D7C9FF) else Color(0x66FFFFFF)
    val lowerGlow = if (darkTheme) Color(0x333F365A) else Color(0x33B7D7F2)

    val hazeModifier = if (hazeState != null) {
        Modifier.hazeEffect(state = hazeState) {
            this.blurRadius = blurRadius.dp
            noiseFactor = 0.08f
        }
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .shadow(
                elevation = 14.dp,
                shape = shape,
                ambientColor = StudyLoveColors.Lavender.copy(alpha = 0.16f)
            )
            .clip(shape)
            .then(hazeModifier)
            .background(
                Brush.linearGradient(
                    colors = listOf(highlight, fallback, tint, lowerGlow)
                )
            )
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = if (darkTheme) 0.24f else 0.78f),
                        Color.White.copy(alpha = if (darkTheme) 0.08f else 0.30f)
                    )
                ),
                shape = shape
            )
    ) {
        Box(Modifier.padding(contentPadding)) {
            content()
        }
    }
}
