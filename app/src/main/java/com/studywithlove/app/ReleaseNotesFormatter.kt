package com.studywithlove.app

/** Converts GitHub Markdown release notes into the compact text used in update dialogs. */
object ReleaseNotesFormatter {
    @JvmStatic
    fun format(raw: String?): String {
        val formatted = raw.orEmpty()
            .replace("\r", "")
            .lineSequence()
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .map { line ->
                var value = line.replace(Regex("^#{1,6}\\s+"), "")
                value = when {
                    value.startsWith("- ") || value.startsWith("* ") || value.startsWith("• ") ->
                        "• " + value.substring(2).trim()
                    value.matches(Regex("^\\d+[.)]\\s+.*")) ->
                        "• " + value.replace(Regex("^\\d+[.)]\\s+"), "")
                    else -> value
                }
                value
            }
            .toList()
            .joinToString("\n")
        return formatted.ifEmpty { "Исправления и улучшения приложения." }
    }
}
