package com.studywithlove.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizMathSessionTest {
    @Test
    fun correctAnswerAdvancesScoreStreakAndRoundProgress() {
        val result = QuizMathSession.applyAnswer(
            answer = 12,
            expectedAnswer = 12,
            score = 40,
            streak = 2,
            bestStreak = 4,
            roundCorrect = 7,
            difficulty = 1,
            timed = true
        )

        assertTrue(result.isCorrect)
        assertEquals(56, result.score)
        assertEquals(3, result.streak)
        assertEquals(4, result.bestStreak)
        assertEquals(8, result.roundCorrect)
        assertEquals(2, result.level)
        assertEquals(16, result.pointsAwarded)
    }

    @Test
    fun incorrectAnswerDoesNotChangeEarnedProgress() {
        val result = QuizMathSession.applyAnswer(
            answer = 11,
            expectedAnswer = 12,
            score = 49,
            streak = 3,
            bestStreak = 5,
            roundCorrect = 9,
            difficulty = 2,
            timed = false
        )

        assertFalse(result.isCorrect)
        assertEquals(49, result.score)
        assertEquals(3, result.streak)
        assertEquals(5, result.bestStreak)
        assertEquals(9, result.roundCorrect)
        assertEquals(1, result.level)
        assertEquals(0, result.pointsAwarded)
    }

    @Test
    fun levelChangesOnlyAfterScoreCrossesFiftyPointBoundary() {
        val result = QuizMathSession.applyAnswer(
            answer = 7,
            expectedAnswer = 7,
            score = 49,
            streak = 0,
            bestStreak = 0,
            roundCorrect = 0,
            difficulty = 0,
            timed = false
        )

        assertEquals(59, result.score)
        assertEquals(2, result.level)
    }
}
