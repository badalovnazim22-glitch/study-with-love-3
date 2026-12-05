package com.studywithlove.app

import java.util.Random

/**
 * Deterministic rules and data preparation for the English vocabulary quiz.
 * Android views, timers and persistence remain outside this class.
 */
object EnglishQuizSession {
    data class AnswerResult(
        val score: Int,
        val bestStreak: Int,
        val roundCorrect: Int,
        val level: Int,
        val pointsAwarded: Int
    )

    @JvmStatic
    fun shuffledQuestionOrder(wordCount: Int, random: Random): MutableList<Int> {
        val order = (0 until wordCount).toMutableList()
        java.util.Collections.shuffle(order, random)
        return order
    }

    @JvmStatic
    fun answerChoices(
        correctTranslation: String,
        translations: List<String>,
        random: Random
    ): List<String> {
        require(translations.isNotEmpty()) { "Translations must not be empty" }
        val choices = mutableListOf(correctTranslation)
        val candidates = translations.distinct().filter { it != correctTranslation }
        require(candidates.size >= 3) { "At least four distinct translations are required" }
        val pool = candidates.toMutableList()
        java.util.Collections.shuffle(pool, random)
        choices.addAll(pool.take(3))
        java.util.Collections.shuffle(choices, random)
        return choices
    }

    @JvmStatic
    fun applyCorrectAnswer(
        score: Int,
        streak: Int,
        bestStreak: Int,
        roundCorrect: Int,
        difficulty: Int,
        timed: Boolean
    ): AnswerResult {
        val points = QuizRules.pointsForCorrectAnswer(difficulty, streak, timed)
        val nextScore = score + points
        return AnswerResult(
            score = nextScore,
            bestStreak = maxOf(bestStreak, streak),
            roundCorrect = roundCorrect + 1,
            level = nextScore / 50 + 1,
            pointsAwarded = points
        )
    }
}
