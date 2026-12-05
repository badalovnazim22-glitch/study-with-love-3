package com.studywithlove.app

import org.junit.Assert.assertEquals
import org.junit.Test

class QuizRulesTest {
    @Test
    fun keepsExistingTimeLimitsForEachDifficulty() {
        assertEquals(15, QuizRules.timeForDifficulty(0))
        assertEquals(10, QuizRules.timeForDifficulty(1))
        assertEquals(6, QuizRules.timeForDifficulty(2))
    }

    @Test
    fun calculatesTimedPointsWithDifficultyAndStreakBonuses() {
        assertEquals(11, QuizRules.pointsForCorrectAnswer(0, 0, true))
        assertEquals(16, QuizRules.pointsForCorrectAnswer(1, 3, true))
        assertEquals(25, QuizRules.pointsForCorrectAnswer(2, 20, true))
    }

    @Test
    fun omitsSpeedBonusInUntimedMode() {
        assertEquals(10, QuizRules.pointsForCorrectAnswer(0, 0, false))
        assertEquals(16, QuizRules.pointsForCorrectAnswer(2, 3, false))
    }

    @Test
    fun capsStreakBonusAtEightPoints() {
        assertEquals(20, QuizRules.pointsForCorrectAnswer(0, 100, false))
    }

    @Test
    fun preservesDifficultyLabels() {
        assertEquals("Лёгкая", QuizRules.difficultyName(0))
        assertEquals("Средняя", QuizRules.difficultyName(1))
        assertEquals("Тяжёлая", QuizRules.difficultyName(2))
    }
}
