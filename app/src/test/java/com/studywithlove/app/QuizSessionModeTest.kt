package com.studywithlove.app

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizSessionModeTest {
    @Test
    fun sessionModeIsExclusiveAndCanBeFinished() {
        val state = QuizSessionModeState()
        state.begin("math")
        assertTrue(state.isActive("math"))
        assertFalse(state.isActive("english"))

        state.begin("english")
        assertFalse(state.isActive("math"))
        assertTrue(state.isActive("english"))

        state.finish("math")
        assertTrue(state.isActive("english"))
        state.finish("english")
        assertFalse(state.isActive("english"))
    }
}
