package com.studywithlove.app

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/**
 * Restores scheduled work and an active focus-timer segment after device startup.
 * Kept as a manifest-instantiated receiver with the same fully-qualified class name.
 */
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action != Intent.ACTION_BOOT_COMPLETED) return

        AppUpdater.scheduleAutomaticChecks(context)
        MainActivity.scheduleReminders(context)
        MainActivity.rescheduleFutureLetterReminders(context)
        WeeklyReportReceiver.schedule(context)
        WeeklyBackupReceiver.schedule(context)
        StudyWidgetProvider.updateAll(context)

        val legacy = context.getSharedPreferences("study_progress", Context.MODE_PRIVATE)
        val runtime = context.getSharedPreferences("timer_runtime", Context.MODE_PRIVATE)

        // Migrate timer state saved by older app versions before trying to resume it.
        if (!runtime.contains("timer_service_end_wall") &&
            legacy.contains("timer_service_end_wall")
        ) {
            runtime.edit()
                .putLong(
                    "timer_service_end_wall",
                    legacy.getLong("timer_service_end_wall", 0L)
                )
                .putLong(
                    "timer_service_duration",
                    legacy.getLong("timer_service_duration", 60000L)
                )
                .putBoolean(
                    "timer_service_break",
                    legacy.getBoolean("timer_service_break", false)
                )
                .apply()
            legacy.edit()
                .remove("timer_service_end_wall")
                .remove("timer_service_duration")
                .remove("timer_service_break")
                .apply()
        }

        if (runtime.getLong("timer_service_end_wall", 0L) > 0L) {
            val timer = Intent(context, FocusTimerService::class.java)
            if (android.os.Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(timer)
            } else {
                context.startService(timer)
            }
        }
    }
}
