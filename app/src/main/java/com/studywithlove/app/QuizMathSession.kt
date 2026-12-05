package com.studywithlove.app

/**
 * Pure state transition for one arithmetic-quiz answer.
 *
 * The UI, timer, persistence and animations remain owned by MainActivity;
 * this class owns only the deterministic round progression rules.
 */
object QuizMathSession {
    data class AnswerResult(
        val correct: Boolean,
        val score: Int,
        val streak: Int,
        val bestStreak: Int,
        val roundCorrect: Int,
        val level: Int,
        val pointsAwarded: Int
    )

    @JvmStatic
    fun applyAnswer(
        answer: Int,
        expectedAnswer: Int,
        score: Int,
        streak: Int,
        bestStreak: Int,
        roundCorrect: Int,
        difficulty: Int,
        timed: Boolean
    ): AnswerResult {
        if (answer != expectedAnswer) {
            return AnswerResult(
                correct = false,
                score = score,
                streak = streak,
                bestStreak = bestStreak,
                roundCorrect = roundCorrect,
                level = score / 50 + 1,
                pointsAwarded = 0
            )
        }

        val nextStreak = streak + 1
        val points = QuizRules.pointsForCorrectAnswer(difficulty, nextStreak, timed)
        val nextScore = score + points
        return AnswerResult(
            correct = true,
            score = nextScore,
            streak = nextStreak,
            bestStreak = maxOf(bestStreak, nextStreak),
            roundCorrect = roundCorrect + 1,
            level = nextScore / 50 + 1,
            pointsAwarded = points
        )
    }
}
