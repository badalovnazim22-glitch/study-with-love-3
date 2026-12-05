package com.studywithlove.app.presentation.home

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeDashboardCalculatorTest {
    @Test
    fun calculatesProgressOnlyForTopicsInExamScope() {
        val result = HomeDashboardCalculator.calculate(
            listOf(
                HomeTopicProgress("A", "One", true, 100),
                HomeTopicProgress("A", "Two", true, 50),
                HomeTopicProgress("B", "Outside scope", false, 100)
            ),
            null,
            null
        )

        assertEquals(2, result.totalTopics)
        assertEquals(1, result.completedTopics)
        assertEquals(50, result.overallPercent)
    }

    @Test
    fun prefersPreviouslyOpenedTopicWhenItStillExists() {
        val result = HomeDashboardCalculator.calculate(
            listOf(
                HomeTopicProgress("A", "First", true, 0),
                HomeTopicProgress("B", "Recent", false, 100)
            ),
            "B",
            "Recent"
        )

        assertEquals("B", result.resumeChapter)
        assertEquals("Recent", result.resumeTopic)
    }

    @Test
    fun choosesFirstUnfinishedTopicInExamScopeWhenNoRecentTopicExists() {
        val result = HomeDashboardCalculator.calculate(
            listOf(
                HomeTopicProgress("A", "Completed", true, 100),
                HomeTopicProgress("B", "Next", true, 35),
                HomeTopicProgress("C", "Outside scope", false, 0)
            ),
            "missing",
            "missing"
        )

        assertEquals("B", result.resumeChapter)
        assertEquals("Next", result.resumeTopic)
    }

    @Test
    fun fallsBackToFirstAvailableTopicWhenExamScopeIsComplete() {
        val result = HomeDashboardCalculator.calculate(
            listOf(
                HomeTopicProgress("A", "First", true, 100),
                HomeTopicProgress("B", "Second", true, 100)
            ),
            null,
            null
        )

        assertEquals("A", result.resumeChapter)
        assertEquals("First", result.resumeTopic)
        assertEquals(100, result.overallPercent)
    }

    @Test
    fun returnsEmptySummaryWhenThereAreNoTopics() {
        val result = HomeDashboardCalculator.calculate(emptyList(), null, null)

        assertEquals(0, result.totalTopics)
        assertEquals(0, result.completedTopics)
        assertEquals(0, result.overallPercent)
        assertFalse(result.hasResumeTopic)
        assertTrue(result.resumeChapter == null)
        assertTrue(result.resumeTopic == null)
    }
}
