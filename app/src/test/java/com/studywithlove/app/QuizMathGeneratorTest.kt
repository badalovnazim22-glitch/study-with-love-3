package com.studywithlove.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Random

class QuizMathGeneratorTest {
    @Test
    fun generatesValidArithmeticForEveryDifficultyAndOperation() {
        for (difficulty in 0..2) {
            val random = Random(100L + difficulty)
            repeat(500) {
                val problem = QuizMathGenerator.createProblem(difficulty, 1 + it % 45, random)
                assertEquals(4, problem.size)
                val (a, b, operation, answer) = problem
                when (operation) {
                    0 -> assertEquals(a + b, answer)
                    1 -> {
                        assertTrue(a >= b)
                        assertTrue(b >= 1)
                        assertEquals(a - b, answer)
                    }
                    2 -> assertEquals(a * b, answer)
                    3 -> {
                        assertTrue(b > 0)
                        assertEquals(0, a % b)
                        assertEquals(a / b, answer)
                    }
                    else -> throw AssertionError("Unknown operation: $operation")
                }
            }
        }
    }

    @Test
    fun divisionQuestionsAlwaysHaveWholeNumberAnswers() {
        val random = Random(42L)
        repeat(300) {
            val problem = QuizMathGenerator.createProblem(2, 20, random)
            if (problem[2] == 3) {
                assertEquals(0, problem[0] % problem[1])
                assertEquals(problem[3], problem[0] / problem[1])
            }
        }
    }

    @Test
    fun preservesRussianExplanationText() {
        assertEquals(
            "Сложи числа: 4 + 5 = 9.",
            QuizMathGenerator.buildExplanation(4, 5, 0, 9)
        )
        assertEquals(
            "Проверь деление умножением: 3 × 4 = 12. Значит, 12 ÷ 3 = 4.",
            QuizMathGenerator.buildExplanation(12, 3, 3, 4)
        )
    }
}
