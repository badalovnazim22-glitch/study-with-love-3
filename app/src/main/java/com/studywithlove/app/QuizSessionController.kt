package com.studywithlove.app

import android.os.Handler
import android.os.Looper
import android.os.SystemClock

/**
 * Owns the lifecycle and countdown clock shared by both quiz modes.
 * UI rendering and result persistence remain in the Activity.
 */
class QuizSessionController(
    private val handler: Handler = Handler(Looper.getMainLooper())
) {
    fun interface TickListener {
        fun onTick(remainingMs: Long, totalMs: Long)
    }

    private val sessionState = QuizSessionModeState()
    private var deadlineElapsedMs: Long = 0L
    private var durationMs: Long = 0L
    private var tickTask: Runnable? = null
    private var generation: Long = 0L

    @Synchronized
    fun beginSession(mode: String) {
        stopTimer()
        sessionState.begin(mode)
    }

    @Synchronized
    fun finishSession(mode: String) {
        if (sessionState.isActive(mode)) {
            stopTimer()
            sessionState.finish(mode)
        }
    }

    @Synchronized
    fun isActive(mode: String): Boolean = sessionState.isActive(mode)

    @Synchronized
    fun remainingMs(): Long =
        if (tickTask == null) -1L else maxOf(0L, deadlineElapsedMs - SystemClock.elapsedRealtime())

    @Synchronized
    fun stopTimer() {
        generation++
        tickTask?.let(handler::removeCallbacks)
        tickTask = null
        deadlineElapsedMs = 0L
        durationMs = 0L
    }

    fun startTimer(
        mode: String,
        durationSeconds: Int,
        listener: TickListener,
        onTimeout: Runnable
    ) {
        stopTimer()
        val token: Long
        synchronized(this) {
            if (!sessionState.isActive(mode)) sessionState.begin(mode)
            durationMs = maxOf(1, durationSeconds).toLong() * 1_000L
            deadlineElapsedMs = SystemClock.elapsedRealtime() + durationMs
            generation++
            token = generation
        }

        lateinit var task: Runnable
        task = Runnable {
            val remaining: Long
            val total: Long
            synchronized(this) {
                if (token != generation || !sessionState.isActive(mode) || tickTask !== task) return@Runnable
                remaining = maxOf(0L, deadlineElapsedMs - SystemClock.elapsedRealtime())
                total = durationMs
                if (remaining == 0L) {
                    tickTask = null
                    deadlineElapsedMs = 0L
                    durationMs = 0L
                }
            }
            if (remaining == 0L) {
                onTimeout.run()
            } else {
                listener.onTick(remaining, total)
                handler.postDelayed(task, 50L)
            }
        }
        synchronized(this) { tickTask = task }
        handler.post(task)
    }
}
