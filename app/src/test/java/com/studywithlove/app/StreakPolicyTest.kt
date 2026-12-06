package com.studywithlove.app

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class StreakPolicyTest {
    @Test
    fun protectionAppliesToOneMissedDayWhenEnabled() {
        assertTrue(
            StreakPolicy.shouldApplyProtection(
                true, "2026-12-04", "2026-12-06", "", "2026-49"
            )
        )
    }

    @Test
    fun protectionDoesNotApplyWhenDisabled() {
        assertFalse(
            StreakPolicy.shouldApplyProtection(
                false, "2026-12-04", "2026-12-06", "", "2026-49"
            )
        )
    }

    @Test
    fun protectionCanBeUsedOnlyOncePerWeek() {
        assertFalse(
            StreakPolicy.shouldApplyProtection(
                true, "2026-12-04", "2026-12-06", "2026-49", "2026-49"
            )
        )
    }

    @Test
    fun protectionDoesNotApplyToTwoOrMoreMissedDays() {
        assertFalse(
            StreakPolicy.shouldApplyProtection(
                true, "2026-12-03", "2026-12-06", "", "2026-49"
            )
        )
    }

    @Test
    fun invalidDatesDoNotPreserveStreak() {
        assertFalse(
            StreakPolicy.shouldApplyProtection(
                true, "not-a-date", "2026-12-06", "", "2026-49"
            )
        )
    }
}
