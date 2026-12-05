package com.studywithlove.app

import android.content.Context
import android.content.SharedPreferences

/**
 * Единый источник состояния Pomodoro. Activity, foreground service и Quick Settings
 * читают один wall-clock deadline из timer_runtime.
 */
object FocusTimerController {
    private const val PREFS = "timer_runtime"
    private val LOCK = Any()

    private fun prefs(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    @JvmStatic
    fun endTime(context: Context): Long =
        prefs(context).getLong("timer_service_end_wall", 0L)

    @JvmStatic
    fun duration(context: Context): Long =
        prefs(context).getLong("timer_service_duration", 0L)

    @JvmStatic
    fun isBreak(context: Context): Boolean =
        prefs(context).getBoolean("timer_service_break", false)

    @JvmStatic
    fun remaining(context: Context): Long =
        maxOf(0L, endTime(context) - System.currentTimeMillis())

    @JvmStatic
    fun isRunning(context: Context): Boolean = remaining(context) > 0L

    /** Returns the absolute end timestamp, or 0 when another segment is already active. */
    @JvmStatic
    fun startSegment(context: Context, durationMs: Long, isBreak: Boolean): Long =
        synchronized(LOCK) {
            val preferences = prefs(context)
            val current = preferences.getLong("timer_service_end_wall", 0L)
            if (current > System.currentTimeMillis()) {
                0L
            } else {
                val duration = maxOf(1000L, durationMs)
                val end = System.currentTimeMillis() + duration
                preferences.edit()
                    .putLong("timer_service_end_wall", end)
                    .putLong("timer_service_duration", duration)
                    .putBoolean("timer_service_break", isBreak)
                    .apply()
                end
            }
        }

    @JvmStatic
    fun clear(context: Context) {
        synchronized(LOCK) {
            clearLocked(prefs(context))
        }
    }

    @JvmStatic
    fun clearIfMatches(context: Context, expectedEnd: Long) {
        synchronized(LOCK) {
            val preferences = prefs(context)
            if (expectedEnd <= 0L ||
                preferences.getLong("timer_service_end_wall", 0L) == expectedEnd
            ) {
                clearLocked(preferences)
            }
        }
    }

    private fun clearLocked(preferences: SharedPreferences) {
        preferences.edit()
            .remove("timer_service_end_wall")
            .remove("timer_service_duration")
            .remove("timer_service_break")
            .apply()
    }

    @JvmStatic
    fun remainingUntil(endWallTime: Long): Long =
        maxOf(0L, endWallTime - System.currentTimeMillis())
}
