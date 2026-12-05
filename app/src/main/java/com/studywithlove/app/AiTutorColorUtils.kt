package com.studywithlove.app

import android.graphics.Color
import kotlin.math.roundToInt

/**
 * Color calculations used by the AI tutor UI.
 *
 * Kept independent from Activity so the contrast and luminance rules can be
 * tested and reused without creating an Android screen.
 */
object AiTutorColorUtils {
    private const val DARK_TEXT = -15264483

    @JvmStatic
    fun luminance(color: Int): Float {
        val red = linearChannel(Color.red(color) / 255.0)
        val green = linearChannel(Color.green(color) / 255.0)
        val blue = linearChannel(Color.blue(color) / 255.0)
        return (0.2126 * red + 0.7152 * green + 0.0722 * blue).toFloat()
    }

    @JvmStatic
    fun adjust(color: Int, factor: Float): Int = Color.rgb(
        (Color.red(color).toDouble() * factor.toDouble()).roundToChannel(),
        (Color.green(color).toDouble() * factor.toDouble()).roundToChannel(),
        (Color.blue(color).toDouble() * factor.toDouble()).roundToChannel()
    )

    @JvmStatic
    fun onAccentTextColor(accent: Int): Int {
        val whiteContrast = contrastRatio(accent, Color.WHITE)
        val darkContrast = contrastRatio(accent, DARK_TEXT)
        return if (whiteContrast >= darkContrast) Color.WHITE else DARK_TEXT
    }

    private fun contrastRatio(first: Int, second: Int): Double {
        val a = luminance(first).toDouble()
        val b = luminance(second).toDouble()
        return (maxOf(a, b) + 0.05) / (minOf(a, b) + 0.05)
    }

    private fun linearChannel(channel: Double): Double =
        if (channel <= 0.04045) channel / 12.92
        else Math.pow((channel + 0.055) / 1.055, 2.4)

    private fun Double.roundToChannel(): Int = coerceIn(0.0, 255.0).roundToInt()
}
