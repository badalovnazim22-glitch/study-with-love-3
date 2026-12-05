package com.studywithlove.app.design

import android.os.Build
import android.view.ViewGroup
import android.graphics.Color as AndroidColor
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
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.platform.LocalView
import eightbitlab.com.blurview.BlurView
import eightbitlab.com.blurview.RenderEffectBlur
import eightbitlab.com.blurview.RenderScriptBlur

/**
 * Shared frosted-glass surface.
 *
 * API 31+: platform RenderEffect blur.
 * API 23–30: BlurView's RenderScript-based algorithm.
 * If initialization is unavailable, the translucent gradient remains as a safe fallback.
 */
@Composable
fun StudyGlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(26.dp),
    blurRadius: Float = 18f,
    darkTheme: Boolean = false,
    contentPadding: PaddingValues = PaddingValues(18.dp),
    content: @Composable () -> Unit
) {
    val rootView = LocalView.current.rootView
    val fallback = if (darkTheme) Color(0xD92B263B) else Color(0xCFFFFFFF)
    val tint = if (darkTheme) Color(0x332A2440) else Color(0x33DDEBFF)
    val highlight = if (darkTheme) Color(0x22D7C9FF) else Color(0x66FFFFFF)

    Box(
        modifier = modifier
            .shadow(14.dp, shape, ambientColor = StudyLoveColors.Lavender.copy(alpha = 0.16f))
            .clip(shape)
            .background(fallback)
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    listOf(highlight, Color.White.copy(alpha = if (darkTheme) 0.12f else 0.46f))
                ),
                shape = shape
            )
    ) {
        AndroidView(
            modifier = Modifier.matchParentSize().clip(shape),
            factory = { context ->
                BlurView(context).apply {
                    setBackgroundColor(AndroidColor.TRANSPARENT)
                    try {
                        val host = rootView as? ViewGroup
                            ?: throw IllegalStateException("Blur host is not a ViewGroup")
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                            setupWith(host, RenderEffectBlur())
                        } else {
                            setupWith(host, RenderScriptBlur(context))
                        }
                        setBlurRadius(blurRadius.coerceIn(1f, 25f))
                        setOverlayColor(tint.toArgb())
                    } catch (_: Throwable) {
                        // Keep a stable opaque-enough fallback instead of risking a broken surface.
                        setBackgroundColor(fallback.toArgb())
                    }
                }
            },
            update = { blur ->
                try {
                    blur.setBlurRadius(blurRadius.coerceIn(1f, 25f))
                    blur.setOverlayColor(tint.toArgb())
                } catch (_: Throwable) {
                    blur.setBackgroundColor(fallback.toArgb())
                }
            }
        )

        Box(
            Modifier
                .matchParentSize()
                .background(
                    Brush.linearGradient(
                        listOf(
                            highlight,
                            tint,
                            if (darkTheme) Color(0x223F365A) else Color(0x22B7D7F2)
                        )
                    )
                )
        )

        Box(Modifier.padding(contentPadding)) {
            content()
        }
    }
}
