package com.studywithlove.app

import java.util.Random

/**
 * Generates the same four-operation arithmetic questions used by the legacy quiz UI.
 * The random source is injected so generation stays deterministic in unit tests.
 */
object QuizMathGenerator {
    @JvmStatic
    fun createProblem(difficulty: Int, level: Int, random: Random): IntArray {
        val safeDifficulty = difficulty.coerceIn(0, 2)
        val scale = (level - 1).coerceIn(0, 40)
        val operation = random.nextInt(4)
        val max = when (safeDifficulty) {
            0 -> minOf(30, 20 + scale)
            1 -> minOf(180, 100 + scale * 2)
            else -> minOf(700, 300 + scale * 10)
        }

        val a: Int
        val b: Int
        val result: Int
        when (operation) {
            0 -> {
                a = 1 + random.nextInt(max)
                b = 1 + random.nextInt(max)
                result = a + b
            }
            1 -> {
                a = 1 + random.nextInt(max)
                b = 1 + random.nextInt(a)
                result = a - b
            }
            2 -> {
                val low = if (safeDifficulty == 2) 12 else 2
                val high = when (safeDifficulty) {
                    0 -> 5
                    1 -> 12
                    else -> 30
                }
                var first = low + random.nextInt(high - low + 1)
                val second = low + random.nextInt(high - low + 1)
                if (safeDifficulty == 2 && random.nextBoolean()) {
                    first += random.nextInt(20)
                }
                a = first
                b = second
                result = a * b
            }
            else -> {
                val divisor: Int
                val quotient: Int
                when (safeDifficulty) {
                    0 -> {
                        divisor = 2 + random.nextInt(4)
                        quotient = 2 + random.nextInt(9)
                    }
                    1 -> {
                        divisor = 2 + random.nextInt(11)
                        quotient = 5 + random.nextInt(16)
                    }
                    else -> {
                        divisor = 12 + random.nextInt(19)
                        quotient = 12 + random.nextInt(29)
                    }
                }
                a = divisor * quotient
                b = divisor
                result = quotient
            }
        }
        return intArrayOf(a, b, operation, result)
    }

    @JvmStatic
    fun buildExplanation(a: Int, b: Int, operation: Int, answer: Int): String =
        when (operation) {
            0 -> "Сложи числа: $a + $b = $answer."
            1 -> "Вычти второе число из первого: $a − $b = $answer."
            2 -> "Умножение — это повторное сложение: $a × $b = $answer."
            else -> "Проверь деление умножением: $b × $answer = $a. Значит, $a ÷ $b = $answer."
        }
}
