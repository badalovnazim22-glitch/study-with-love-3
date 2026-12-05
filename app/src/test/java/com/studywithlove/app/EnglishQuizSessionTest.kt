package com.studywithlove.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Random

class EnglishQuizSessionTest {
    @Test
    fun everyDifficultyContainsWordTranslationPairs() {
        assertEquals(3, EnglishQuizContent.words.size)
        EnglishQuizContent.words.forEach { difficulty ->
            assertTrue(difficulty.isNotEmpty())
            difficulty.forEach { pair ->
                assertEquals(2, pair.size)
                assertTrue(pair[0].isNotBlank())
                assertTrue(pair[1].isNotBlank())
            }
        }
    }

    @Test
    fun questionOrderContainsEveryWordExactlyOnce() {
        EnglishQuizContent.words.forEachIndexed { index, words ->
            val order = EnglishQuizSession.shuffledQuestionOrder(words.size, Random(10L + index))
            assertEquals(words.indices.toSet(), order.toSet())
            assertEquals(words.size, order.size)
        }
    }

    @Test
    fun choicesContainCorrectTranslationAndThreeDistinctAlternatives() {
        val translations = EnglishQuizContent.words[0].map { it[1] }
        val choices = EnglishQuizSession.answerChoices(
            translations[0], translations, Random(42L)
        )
        assertEquals(4, choices.size)
        assertTrue(choices.contains(translations[0]))
        assertEquals(4, choices.distinct().size)
    }

    @Test
    fun correctAnswerUpdatesScoreStreakAndLevel() {
        val result = EnglishQuizSession.applyCorrectAnswer(
            score = 49,
            streak = 3,
            bestStreak = 5,
            roundCorrect = 8,
            difficulty = 1,
            timed = true
        )
        assertEquals(65, result.score)
        assertEquals(5, result.bestStreak)
        assertEquals(9, result.roundCorrect)
        assertEquals(2, result.level)
        assertEquals(16, result.pointsAwarded)
    }
}
