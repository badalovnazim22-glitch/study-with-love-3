package com.studywithlove.app

/**
 * Small platform-independent state holder for the single active quiz session.
 */
class QuizSessionModeState {
    private var mode: String? = null

    @Synchronized
    fun begin(nextMode: String) {
        require(nextMode == "math" || nextMode == "english")
        mode = nextMode
    }

    @Synchronized
    fun finish(expectedMode: String) {
        if (mode == expectedMode) mode = null
    }

    @Synchronized
    fun isActive(expectedMode: String): Boolean = mode == expectedMode
}
