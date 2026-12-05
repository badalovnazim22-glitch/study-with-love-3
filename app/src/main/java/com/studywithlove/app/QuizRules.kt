package com.studywithlove.app

/**
 * Pure quiz rules shared by the legacy screen and the Kotlin migration.
 * Keep the existing scoring behavior stable while UI ownership moves out of MainActivity.
 */
object QuizRules {
    @JvmStatic
    fun timeForDifficulty(difficulty: Int): Int = when (difficulty) {
        0 -> 15
        1 -> 10
        else -> 6
    }

    @JvmStatic
    fun pointsForCorrectAnswer(difficulty: Int, streak: Int, timed: Boolean): Int {
        val difficultyBonus = difficulty * 2
        val streakBonus = minOf(8, maxOf(0, streak - 1))
        val speedBonus = if (timed) difficulty + 1 else 0
        return 10 + difficultyBonus + streakBonus + speedBonus
    }

    @JvmStatic
    fun difficultyName(difficulty: Int): String = when (difficulty) {
        0 -> "Лёгкая"
        1 -> "Средняя"
        else -> "Тяжёлая"
    }
}
