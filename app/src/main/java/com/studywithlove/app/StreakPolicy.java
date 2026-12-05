package com.studywithlove.app;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/** Shared policy for the optional one-day weekly study-streak protection. */
public final class StreakPolicy {
    private StreakPolicy() {}

    public static boolean shouldApplyProtection(
            boolean enabled,
            String lastStudyDate,
            String targetDate,
            String protectedWeek,
            String currentWeek) {
        if (!enabled || lastStudyDate == null || targetDate == null
                || currentWeek == null || currentWeek.isEmpty()
                || currentWeek.equals(protectedWeek)) {
            return false;
        }
        try {
            return LocalDate.parse(lastStudyDate).plusDays(2).equals(LocalDate.parse(targetDate));
        } catch (DateTimeParseException ignored) {
            return false;
        }
    }
}
