package com.studywithlove.app

import java.time.LocalDate
import java.time.format.DateTimeParseException

/**
 * Shared policy for the optional one-day weekly study-streak protection.
 *
 * Kept as a Kotlin object with @JvmStatic so legacy Java callers and tests
 * continue to use StreakPolicy.shouldApplyProtection(...) unchanged.
 */
object StreakPolicy {
    @JvmStatic
    fun shouldApplyProtection(
        enabled: Boolean,
        lastStudyDate: String?,
        targetDate: String?,
        protectedWeek: String?,
        currentWeek: String?
    ): Boolean {
        if (
            !enabled ||
            lastStudyDate == null ||
            targetDate == null ||
            currentWeek.isNullOrEmpty() ||
            currentWeek == protectedWeek
        ) {
            return false
        }

        return try {
            LocalDate.parse(lastStudyDate).plusDays(2) == LocalDate.parse(targetDate)
        } catch (_: DateTimeParseException) {
            false
        }
    }
}
