package com.studywithlove.app;

import org.junit.Test;
import static org.junit.Assert.*;

public class StreakPolicyTest {
    @Test public void protectionAppliesToOneMissedDayWhenEnabled() {
        assertTrue(StreakPolicy.shouldApplyProtection(
                true, "2026-12-04", "2026-12-06", "", "2026-49"));
    }

    @Test public void protectionDoesNotApplyWhenDisabled() {
        assertFalse(StreakPolicy.shouldApplyProtection(
                false, "2026-12-04", "2026-12-06", "", "2026-49"));
    }

    @Test public void protectionCanBeUsedOnlyOncePerWeek() {
        assertFalse(StreakPolicy.shouldApplyProtection(
                true, "2026-12-04", "2026-12-06", "2026-49", "2026-49"));
    }

    @Test public void protectionDoesNotApplyToTwoOrMoreMissedDays() {
        assertFalse(StreakPolicy.shouldApplyProtection(
                true, "2026-12-03", "2026-12-06", "", "2026-49"));
    }

    @Test public void invalidDatesDoNotPreserveStreak() {
        assertFalse(StreakPolicy.shouldApplyProtection(
                true, "not-a-date", "2026-12-06", "", "2026-49"));
    }
}
