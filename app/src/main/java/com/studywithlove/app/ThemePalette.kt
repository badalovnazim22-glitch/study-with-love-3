package com.studywithlove.app

import android.content.Context
import android.content.SharedPreferences
import android.content.res.Configuration
import android.graphics.Color
import android.os.Build
import java.util.Calendar

/** Single source of truth for application theme colors and effective day/night state. */
class ThemePalette private constructor(
    @JvmField val theme: String,
    @JvmField val background: Int,
    @JvmField val accent: Int,
    @JvmField val decorativeAccent: Int,
    @JvmField val onAccent: Int,
    @JvmField val success: Int,
    @JvmField val error: Int,
    @JvmField val soft: Int,
    @JvmField val text: Int,
    @JvmField val muted: Int,
    @JvmField val surface: Int,
    @JvmField val border: Int,
    @JvmField val dark: Boolean,
    @JvmField val accentDecorative: Boolean
) {
    companion object {
        @JvmStatic
        fun effectiveTheme(context: Context, prefs: SharedPreferences?): String {
            val theme = prefs?.getString("app_theme", "lavender") ?: "lavender"
            if (prefs?.getBoolean("scheduled_dark_enabled", false) == true) {
                val now = Calendar.getInstance(AppTime.zone())
                val current = now.get(Calendar.HOUR_OF_DAY) * 60 + now.get(Calendar.MINUTE)
                val start = parseClock(prefs.getString("scheduled_dark_start", "21:00"), 1260)
                val end = parseClock(prefs.getString("scheduled_dark_end", "07:00"), 420)
                if (if (start <= end) current >= start && current < end else current >= start || current < end) {
                    return "night"
                }
            }
            return theme
        }

        private fun parseClock(value: String?, fallback: Int): Int {
            return try {
                val parts = value!!.split(":")
                (parts[0].toInt() * 60 + parts[1].toInt()).coerceIn(0, 1439)
            } catch (_: Exception) {
                fallback
            }
        }

        @JvmStatic
        fun resolve(context: Context, prefs: SharedPreferences?): ThemePalette =
            resolveTheme(context, prefs, effectiveTheme(context, prefs))

        @JvmStatic
        fun resolveTheme(context: Context, prefs: SharedPreferences?, requestedTheme: String?): ThemePalette {
            var theme = requestedTheme ?: "lavender"
            val systemDark = (context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                Configuration.UI_MODE_NIGHT_YES
            var bg = 0xFFF8F7FC.toInt()
            var accent = 0xFF71639B.toInt()
            var soft = 0xFFF0EDFA.toInt()
            var ink = 0xFF292638.toInt()
            var muted = 0xFF858096.toInt()
            var surface = 0xFFFFFFFF.toInt()
            var border = 0xFFE5E1EF.toInt()

            when (theme) {
                "pink" -> {
                    bg = 0xFFFFF9F7.toInt(); accent = 0xFFC97891.toInt(); soft = 0xFFFCEEF2.toInt()
                    ink = 0xFF3F3439.toInt(); muted = 0xFF75666D.toInt(); surface = 0xFFFFFFFF.toInt(); border = 0xFFF0DCE4.toInt()
                }
                "lavender" -> {
                    bg = 0xFFF8F7FC.toInt(); accent = 0xFF71639B.toInt(); soft = 0xFFF0EDFA.toInt()
                    ink = 0xFF292638.toInt(); muted = 0xFF858096.toInt(); surface = 0xFFFFFFFF.toInt(); border = 0xFFE5E1EF.toInt()
                }
                "lilac" -> {
                    bg = 0xFFF7F6FC.toInt(); accent = 0xFFA18BCB.toInt(); soft = 0xFFF0EDFA.toInt()
                    ink = 0xFF302B40.toInt(); muted = 0xFF858096.toInt(); surface = 0xFFFFFFFF.toInt(); border = 0xFFE5E1EF.toInt()
                }
                "mint" -> {
                    bg = 0xFFF5FAF7.toInt(); accent = 0xFF659B86.toInt(); soft = 0xFFEAF5EF.toInt()
                    ink = 0xFF34443D.toInt(); muted = 0xFF60786B.toInt(); surface = 0xFFFEFFFE.toInt(); border = 0xFFDCEBE2.toInt()
                }
                "night" -> {
                    bg = 0xFF191A1D.toInt(); accent = 0xFFB9BEC7.toInt(); soft = 0xFF303238.toInt()
                    ink = 0xFFF1F2F4.toInt(); muted = 0xFFB2B6BE.toInt(); surface = 0xFF25272C.toInt(); border = 0xFF41444B.toInt()
                }
                "white" -> {
                    bg = 0xFFF7F8FA.toInt(); accent = 0xFF65758B.toInt(); soft = 0xFFE9EDF2.toInt()
                    ink = 0xFF303844.toInt(); muted = 0xFF65717F.toInt(); surface = 0xFFFFFFFF.toInt(); border = 0xFFDCE1E8.toInt()
                }
                "brown" -> {
                    bg = 0xFFF7F1EA.toInt(); accent = 0xFF8B6046.toInt(); soft = 0xFFEDE0D2.toInt()
                    ink = 0xFF49382E.toInt(); muted = 0xFF796657.toInt(); surface = 0xFFFFFCF7.toInt(); border = 0xFFE6D8C9.toInt()
                }
                "gold" -> {
                    bg = 0xFFFFF8DF.toInt(); accent = 0xFFC49318.toInt(); soft = 0xFFF5E2A6.toInt()
                    ink = 0xFF49340B.toInt(); muted = 0xFF795B1E.toInt(); surface = 0xFFFFFBEA.toInt(); border = 0xFFE9D79A.toInt()
                }
                "luxury" -> {
                    bg = 0xFF211B18.toInt(); accent = 0xFFD6B36A.toInt(); soft = 0xFF3A3028.toInt()
                    ink = 0xFFF3E7D0.toInt(); muted = 0xFFC5B598.toInt(); surface = 0xFF30251F.toInt(); border = 0xFF78613D.toInt()
                }
                "sky" -> {
                    bg = 0xFFF1F8FC.toInt(); accent = 0xFF5D91B5.toInt(); soft = 0xFFE1EFF8.toInt()
                    ink = 0xFF304656.toInt(); muted = 0xFF5E788A.toInt(); surface = 0xFFFFFFFF.toInt(); border = 0xFFD5E6F0.toInt()
                }
                "peach" -> {
                    bg = 0xFFFFF5EF.toInt(); accent = 0xFFD88968.toInt(); soft = 0xFFFBE5D9.toInt()
                    ink = 0xFF513D34.toInt(); muted = 0xFF856C60.toInt(); surface = 0xFFFFFCF9.toInt(); border = 0xFFF0D8CA.toInt()
                }
                "red" -> {
                    bg = 0xFFFFF5F4.toInt(); accent = 0xFFB32635.toInt(); soft = 0xFFF8E2E3.toInt()
                    ink = 0xFF4B2026.toInt(); muted = 0xFF81595E.toInt(); surface = 0xFFFFFCFC.toInt(); border = 0xFFEED1D4.toInt()
                }
                "lv" -> {
                    bg = 0xFFF4E8D5.toInt(); accent = 0xFF76502F.toInt(); soft = 0xFFE7D2B3.toInt()
                    ink = 0xFF3B281C.toInt(); muted = 0xFF76604A.toInt(); surface = 0xFFFFF9EF.toInt(); border = 0xFFDCC8A8.toInt()
                }
                "custom" -> {
                    val customBg = prefs?.getString("custom_theme_background", "light") ?: "light"
                    when (customBg) {
                        "black" -> {
                            bg = 0xFF101114.toInt(); soft = 0xFF202226.toInt(); ink = 0xFFF2F2F4.toInt()
                            muted = 0xFFAAAAB2.toInt(); surface = 0xFF181A1E.toInt(); border = 0xFF383A40.toInt()
                        }
                        "dark" -> {
                            bg = 0xFF292B30.toInt(); soft = 0xFF383B42.toInt(); ink = 0xFFF3F4F6.toInt()
                            muted = 0xFFB8BBC3.toInt(); surface = 0xFF30333A.toInt(); border = 0xFF484B53.toInt()
                        }
                        else -> {
                            bg = 0xFFF7F8FA.toInt(); soft = 0xFFE9EDF2.toInt(); ink = 0xFF303844.toInt()
                            muted = 0xFF65717F.toInt(); surface = 0xFFFFFFFF.toInt(); border = 0xFFDCE1E8.toInt()
                        }
                    }
                    accent = prefs?.getInt("app_accent_color", 0xFF71639B.toInt()) ?: 0xFF71639B.toInt()
                }
                "system" -> {
                    if (systemDark) {
                        bg = 0xFF17151D.toInt(); accent = 0xFFE39AB5.toInt(); soft = 0xFF302735.toInt()
                        ink = 0xFFF4EAF0.toInt(); muted = 0xFFC8BDC8.toInt(); surface = 0xFF25212B.toInt(); border = 0xFF403541.toInt()
                    }
                    if (Build.VERSION.SDK_INT >= 31) {
                        try {
                            val resources = context.resources
                            val a = resources.getIdentifier("system_accent1_600", "color", "android")
                            val b = resources.getIdentifier(if (systemDark) "system_neutral1_900" else "system_neutral1_10", "color", "android")
                            val c = resources.getIdentifier(if (systemDark) "system_neutral1_800" else "system_neutral1_50", "color", "android")
                            val d = resources.getIdentifier(if (systemDark) "system_neutral1_50" else "system_neutral1_900", "color", "android")
                            if (a != 0) accent = resources.getColor(a, context.theme)
                            if (b != 0) bg = resources.getColor(b, context.theme)
                            if (c != 0) soft = resources.getColor(c, context.theme)
                            if (d != 0) ink = resources.getColor(d, context.theme)
                            surface = soft
                            border = if (systemDark) 0xFF45414B.toInt() else 0xFFE2DFE8.toInt()
                            muted = if (systemDark) 0xFFBDB5C1.toInt() else 0xFF827A83.toInt()
                        } catch (_: Exception) {
                        }
                    }
                }
                else -> {
                    theme = "lavender"
                    bg = 0xFFF8F7FC.toInt(); accent = 0xFF71639B.toInt(); soft = 0xFFF0EDFA.toInt()
                    ink = 0xFF292638.toInt(); muted = 0xFF858096.toInt(); surface = 0xFFFFFFFF.toInt(); border = 0xFFE5E1EF.toInt()
                }
            }

            val dark = isDark(bg)
            if (prefs?.contains("app_accent_color") == true && theme != "custom" && theme != "system") {
                accent = prefs.getInt("app_accent_color", accent)
            }
            val decorativeAccent = accent
            val accentDecorative = contrastRatio(accent, bg) < 4.5
            accent = ensureContrast(accent, bg, 4.5)
            val onAccent = if (contrastRatio(Color.WHITE, accent) >= contrastRatio(0xFF111111.toInt(), accent)) {
                Color.WHITE
            } else {
                0xFF111111.toInt()
            }
            val success = ensureContrast(0xFF287A43.toInt(), bg, 4.5)
            val error = ensureContrast(0xFFB64242.toInt(), bg, 4.5)
            return ThemePalette(theme, bg, accent, decorativeAccent, onAccent, success, error, soft, ink, muted, surface, border, dark, accentDecorative)
        }

        @JvmStatic
        fun contrastRatio(first: Int, second: Int): Double {
            val a = relativeLuminance(first)
            val b = relativeLuminance(second)
            return (maxOf(a, b) + 0.05) / (minOf(a, b) + 0.05)
        }

        private fun relativeLuminance(color: Int): Double {
            val r = linear((color shr 16) and 255)
            val g = linear((color shr 8) and 255)
            val b = linear(color and 255)
            return 0.2126 * r + 0.7152 * g + 0.0722 * b
        }

        private fun ensureContrast(foreground: Int, background: Int, minimum: Double): Int {
            if (contrastRatio(foreground, background) >= minimum) return foreground
            val black = 0xFF111111.toInt()
            val white = Color.WHITE
            val target = if (contrastRatio(black, background) >= contrastRatio(white, background)) black else white
            var low = 0
            var high = 100
            repeat(10) {
                val mid = (low + high) / 2
                val candidate = blend(foreground, target, mid / 100f)
                if (contrastRatio(candidate, background) >= minimum) high = mid else low = mid + 1
            }
            return blend(foreground, target, high / 100f)
        }

        private fun blend(foreground: Int, background: Int, weight: Float): Int {
            val w = weight.coerceIn(0f, 1f)
            return Color.rgb(
                (Color.red(foreground) * (1 - w) + Color.red(background) * w).toInt().let { kotlin.math.round(it.toDouble()).toInt() },
                (Color.green(foreground) * (1 - w) + Color.green(background) * w).toInt().let { kotlin.math.round(it.toDouble()).toInt() },
                (Color.blue(foreground) * (1 - w) + Color.blue(background) * w).toInt().let { kotlin.math.round(it.toDouble()).toInt() }
            )
        }

        private fun isDark(color: Int): Boolean {
            val r = linear((color shr 16) and 255)
            val g = linear((color shr 8) and 255)
            val b = linear(color and 255)
            return 0.2126 * r + 0.7152 * g + 0.0722 * b < 0.45
        }

        private fun linear(channel: Int): Double {
            val x = channel / 255.0
            return if (x <= 0.04045) x / 12.92 else Math.pow((x + 0.055) / 1.055, 2.4)
        }

        @JvmStatic
        fun accentStyleForColor(color: Int): Int {
            val colors = intArrayOf(
                0xFFC97891.toInt(), 0xFF71639B.toInt(), 0xFFA18BCB.toInt(), 0xFF659B86.toInt(),
                0xFFE39AB5.toInt(), 0xFF65758B.toInt(), 0xFF8B6046.toInt(), 0xFFC49318.toInt(),
                0xFFD6B36A.toInt(), 0xFF5D91B5.toInt(), 0xFFD88968.toInt(), 0xFFB32635.toInt(),
                0xFF76502F.toInt()
            )
            val styles = intArrayOf(
                R.style.AppAccentPink, R.style.AppAccentLavender, R.style.AppAccentLilac, R.style.AppAccentMint,
                R.style.AppAccentNight, R.style.AppAccentWhite, R.style.AppAccentBrown, R.style.AppAccentGold,
                R.style.AppAccentLuxury, R.style.AppAccentSky, R.style.AppAccentPeach, R.style.AppAccentRed,
                R.style.AppAccentLv
            )
            var best = 0
            var distance = Long.MAX_VALUE
            for (i in colors.indices) {
                val dr = Color.red(color) - Color.red(colors[i])
                val dg = Color.green(color) - Color.green(colors[i])
                val db = Color.blue(color) - Color.blue(colors[i])
                val d = dr.toLong() * dr + dg.toLong() * dg + db.toLong() * db
                if (d < distance) {
                    distance = d
                    best = i
                }
            }
            return styles[best]
        }

        @JvmStatic
        fun swatch(key: String): Int = when (key) {
            "pink" -> 0xFFC97891.toInt()
            "lavender" -> 0xFF71639B.toInt()
            "lilac" -> 0xFFA18BCB.toInt()
            "mint" -> 0xFF659B86.toInt()
            "night" -> 0xFF393443.toInt()
            "white" -> 0xFF65758B.toInt()
            "brown" -> 0xFF8B6046.toInt()
            "gold" -> 0xFFC49318.toInt()
            "luxury" -> 0xFFD6B36A.toInt()
            "sky" -> 0xFF5D91B5.toInt()
            "peach" -> 0xFFD88968.toInt()
            "red" -> 0xFFB32635.toInt()
            "lv" -> 0xFFB99A68.toInt()
            else -> 0xFF71639B.toInt()
        }
    }
}
