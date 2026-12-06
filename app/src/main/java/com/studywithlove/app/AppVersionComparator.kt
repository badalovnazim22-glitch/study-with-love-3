package com.studywithlove.app

/**
 * Numeric dotted-version comparison shared by the updater and tests.
 * Non-numeric suffixes are ignored exactly as in the legacy updater.
 */
object AppVersionComparator {
    @JvmStatic
    fun compare(first: String, second: String): Int {
        val a = first.split(".")
        val b = second.split(".")
        val count = maxOf(a.size, b.size)
        for (index in 0 until count) {
            val x = a.getOrNull(index)?.let(::parsePart) ?: 0
            val y = b.getOrNull(index)?.let(::parsePart) ?: 0
            if (x != y) return x.compareTo(y)
        }
        return 0
    }

    private fun parsePart(value: String): Int {
        val digits = value.replace(Regex("[^0-9]"), "")
        return digits.toIntOrNull() ?: 0
    }
}
