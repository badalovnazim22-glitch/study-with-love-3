package com.studywithlove.app

import org.junit.Assert.assertEquals
import org.junit.Test

class AppVersionComparatorTest {
    @Test fun comparesNumericSegments() {
        assertEquals(1, AppVersionComparator.compare("5.10", "5.9"))
        assertEquals(-1, AppVersionComparator.compare("5.2", "5.3"))
        assertEquals(0, AppVersionComparator.compare("5.2.0", "5.2"))
    }

    @Test fun ignoresNonNumericSuffixesLikeLegacyUpdater() {
        assertEquals(0, AppVersionComparator.compare("5.2-beta", "5.2"))
    }
}

class ReleaseNotesFormatterTest {
    @Test fun formatsHeadingsBulletsAndNumberedItems() {
        assertEquals(
            "Что нового\n• Исправили ошибки\n• Новый экран",
            ReleaseNotesFormatter.format("# Что нового\n- Исправили ошибки\n1. Новый экран")
        )
    }

    @Test fun providesFallbackForEmptyNotes() {
        assertEquals("Исправления и улучшения приложения.", ReleaseNotesFormatter.format("  "))
    }
}
