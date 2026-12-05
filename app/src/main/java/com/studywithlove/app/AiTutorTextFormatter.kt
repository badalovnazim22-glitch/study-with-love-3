package com.studywithlove.app

/**
 * Small fallback formatter used when Markwon is not available.
 * Keeps the legacy HTML escaping and supported inline/math substitutions.
 */
object AiTutorTextFormatter {
    @JvmStatic
    fun formatMarkdown(value: String): String {
        var safe = value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
        safe = safe.replace(Regex("(?m)^### (.+)$"), "<big><b>$1</b></big>")
        safe = safe.replace(Regex("(?m)^## (.+)$"), "<big><b>$1</b></big>")
        safe = safe.replace(Regex("(?m)^# (.+)$"), "<big><b>$1</b></big>")
        safe = safe.replace(Regex("(?m)^\\s*[-*] +"), "• ")
        safe = safe.replace(Regex("(?m)^\\d+\\. +"), "• ")
        safe = safe.replace(Regex("\\x60([^\\x60]+)\\x60"), "<tt>$1</tt>")
        safe = safe.replace(Regex("\\*\\*(.+?)\\*\\*"), "<b>$1</b>")
        safe = safe.replace(Regex("(?<!\\*)\\*([^*\\n]+)\\*(?!\\*)"), "<i>$1</i>")
        // Common LaTeX commands are converted to readable mathematical symbols.
        safe = safe.replace(Regex("\\\\times"), "×").replace(Regex("\\\\cdot"), "·")
            .replace(Regex("\\\\div"), "÷").replace(Regex("\\\\pi"), "π")
            .replace(Regex("\\\\leq?"), "≤").replace(Regex("\\\\geq?"), "≥")
            .replace(Regex("\\\\neq"), "≠").replace(Regex("\\\\infty"), "∞")
            .replace(Regex("\\\\left"), "").replace(Regex("\\\\right"), "")
            .replace(Regex("\\\\,"), " ").replace(Regex("\\\\;"), " ")
        safe = safe.replace(Regex("\\\\sqrt\\{([^{}]+)\\}"), "√($1)")
        safe = safe.replace(Regex("\\\\frac\\{([^{}]+)\\}\\{([^{}]+)\\}"), "($1)/($2)")
        safe = safe.replace(Regex("\\^\\{([^{}]+)\\}"), "^($1)")
        safe = safe.replace(Regex("\\$\\$([\\s\\S]+?)\\$\\$"), "<br><tt>$1</tt><br>")
        safe = safe.replace(Regex("\\$([^$\\n]+)\\$"), "<tt>$1</tt>")
        return safe.replace("\\n", "<br>")
    }
}
