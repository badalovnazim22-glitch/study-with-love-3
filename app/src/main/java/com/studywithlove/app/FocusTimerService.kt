package com.studywithlove.app

import android.app.AlarmManager
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.media.RingtoneManager
import android.net.Uri
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.VibrationEffect
import android.os.Vibrator
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TreeSet

class FocusTimerService : Service() {
    companion object {
        const val ACTION_START = "focus_start"
        const val ACTION_STOP = "focus_stop"
        const val ACTION_PAUSE = "focus_pause"

        private const val CHANNEL = "focus_timer"
        private const val FINISH_CHANNEL = "focus_timer_finish_v2"
        private const val PREFS = "study_progress"
        private const val FOREGROUND_NOTIFICATION_ID = 920
        private const val FINISH_NOTIFICATION_ID = 921
    }

    private val handler = Handler(Looper.getMainLooper())
    private var endAt = 0L
    private var segmentDuration = 0L
    private var currentBreak = false
    private var tick: Runnable? = null
    private lateinit var notificationManager: NotificationManager

    private fun tr(ru: String, en: String, az: String): String {
        val language = getSharedPreferences(PREFS, MODE_PRIVATE).getString("app_language", "ru")
        return when (language) {
            "en" -> en
            "az" -> az
            else -> ru
        }
    }

    override fun onCreate() {
        super.onCreate()
        notificationManager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= 26) {
            notificationManager.createNotificationChannel(
                NotificationChannel(
                    CHANNEL,
                    tr("Таймер Study with Love", "Study with Love timer", "Study with Love taymeri"),
                    NotificationManager.IMPORTANCE_LOW
                )
            )
            for (vibrate in booleanArrayOf(true, false)) {
                val finishId = FINISH_CHANNEL + if (vibrate) "_v" else "_silent"
                val finishChannel = NotificationChannel(
                    finishId,
                    tr(
                        "Окончание фокус-сессии",
                        "Focus session finished",
                        "Fokus sessiyası bitdi"
                    ),
                    NotificationManager.IMPORTANCE_HIGH
                )
                finishChannel.setSound(null, null)
                finishChannel.enableVibration(vibrate)
                notificationManager.createNotificationChannel(finishChannel)
            }
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent != null && ACTION_STOP == intent.action) {
            if (!intent.getBooleanExtra("break", false)) {
                recordFocus(
                    intent.getLongExtra("elapsed_ms", 0L),
                    dateKey(System.currentTimeMillis())
                )
            }
            FocusTimerController.clearIfMatches(
                this, intent.getLongExtra("expected_end_wall", 0L)
            )
            stopForeground(true)
            stopSelf()
            return START_NOT_STICKY
        }

        if (intent != null && ACTION_PAUSE == intent.action) {
            if (!intent.getBooleanExtra("break", false)) {
                val elapsed = intent.getLongExtra("elapsed_ms", 0L).coerceAtLeast(0L)
                recordFocus(elapsed, dateKey(System.currentTimeMillis()))
                recordPause(elapsed)
            }
            FocusTimerController.clearIfMatches(
                this, intent.getLongExtra("expected_end_wall", 0L)
            )
            stopForeground(true)
            stopSelf()
            return START_NOT_STICKY
        }

        if (intent == null) {
            val prefs = getSharedPreferences("timer_runtime", MODE_PRIVATE)
            val wallEnd = FocusTimerController.endTime(this)
            if (wallEnd <= 0L) {
                stopSelf()
                return START_NOT_STICKY
            }
            currentBreak = prefs.getBoolean("timer_service_break", false)
            segmentDuration = prefs.getLong("timer_service_duration", 60000L)
            endAt = wallEnd
        } else {
            val existingEnd = FocusTimerController.endTime(this)
            if (existingEnd > System.currentTimeMillis()) {
                endAt = existingEnd
                segmentDuration = FocusTimerController.duration(this)
                currentBreak = FocusTimerController.isBreak(this)
            } else {
                segmentDuration = intent.getLongExtra("duration_ms", 60000L).coerceAtLeast(1000L)
                currentBreak = intent.getBooleanExtra("break", false)
                endAt = FocusTimerController.startSegment(this, segmentDuration, currentBreak)
                if (endAt <= 0L) {
                    endAt = FocusTimerController.endTime(this)
                    segmentDuration = FocusTimerController.duration(this)
                    currentBreak = FocusTimerController.isBreak(this)
                }
                if (endAt <= 0L) return START_NOT_STICKY
            }
        }

        startForeground(
            FOREGROUND_NOTIFICATION_ID,
            build(
                tr("Таймер работает", "Timer is running", "Taymer işləyir"),
                tr("Осталось ", "Remaining ", "Qalıb ") +
                    format((endAt - System.currentTimeMillis()).coerceAtLeast(0L)),
                false
            )
        )

        tick?.let(handler::removeCallbacks)
        tick = object : Runnable {
            override fun run() {
                val left = endAt - System.currentTimeMillis()
                if (left <= 0L) {
                    finish(currentBreak)
                    return
                }
                notificationManager.notify(
                    FOREGROUND_NOTIFICATION_ID,
                    build(
                        tr("Таймер работает", "Timer is running", "Taymer işləyir"),
                        tr("Осталось ", "Remaining ", "Qalıb ") + format(left),
                        false
                    )
                )
                handler.postDelayed(this, 1000L)
            }
        }
        if (endAt <= System.currentTimeMillis()) finish(currentBreak) else handler.post(tick!!)
        return START_STICKY
    }

    private fun finish(rest: Boolean) {
        tick?.let(handler::removeCallbacks)
        if (!rest) {
            val finishWall = endAt
            val finishDate = dateKey(finishWall)
            recordFocus(segmentDuration, finishDate)
            recordStudyDay(finishDate)

            val stats = getSharedPreferences(PREFS, MODE_PRIVATE)
            stats.edit()
                .putInt(
                    "pomodoro_completed_sessions_$finishDate",
                    stats.getInt("pomodoro_completed_sessions_$finishDate", 0) + 1
                )
                .putInt(
                    "pomodoro_completed_total",
                    stats.getInt("pomodoro_completed_total", 0) + 1
                )
                .putInt("pomodoro_cycle_count", (stats.getInt("pomodoro_cycle_count", 0) + 1) % 4)
                .putLong("pomodoro_last_finish_wall", finishWall)
                .apply()

            stats.edit()
                .putInt("postcard_focus_count", stats.getInt("postcard_focus_count", 0) + 1)
                .putInt("flower_petals", stats.getInt("flower_petals", 0) + 1)
                .apply()

            StudyWidgetProvider.updateAll(this)
            if (!MainActivity.activityVisible) {
                stats.edit()
                    .putBoolean("diary_prefill_timer_win", true)
                    .putBoolean("timer_finish_prompt_pending", true)
                    .apply()
            }
        }

        FocusTimerController.clearIfMatches(this, endAt)
        val settings = getSharedPreferences(PREFS, MODE_PRIVATE)
        val hapticsEnabled = settings.getBoolean("haptics_enabled", true)
        if (hapticsEnabled && !MainActivity.activityVisible) {
            try {
                val vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator
                val pattern = longArrayOf(0L, 350L, 180L, 550L)
                if (Build.VERSION.SDK_INT >= 26) {
                    vibrator.vibrate(VibrationEffect.createWaveform(pattern, -1))
                } else {
                    @Suppress("DEPRECATION")
                    vibrator.vibrate(pattern, -1)
                }
            } catch (_: Exception) {
                // Haptics are optional and must not interrupt timer completion.
            }
        }

        val finishChannel = FINISH_CHANNEL + if (hapticsEnabled) "_v" else "_silent"
        val builder = if (Build.VERSION.SDK_INT >= 26) {
            Notification.Builder(this, finishChannel)
        } else {
            Notification.Builder(this)
        }
        builder.setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(
                if (rest) tr("Перерыв окончен", "Break finished", "Fasilə bitdi")
                else tr("Фокус-сессия завершена", "Focus session finished", "Fokus sessiyası bitdi")
            )
            .setContentText(
                if (rest) {
                    tr(
                        "Можно возвращаться к занятиям",
                        "You can get back to studying",
                        "Dərsə qayıda bilərsən"
                    )
                } else {
                    tr(
                        "Отличная работа! Запиши маленькую победу в дневник.",
                        "Great work! Save this little win in your diary.",
                        "Əla iş! Bu kiçik uğuru gündəliyinə yaz."
                    )
                }
            )
            .setAutoCancel(true)
            .setVibrate(if (hapticsEnabled) longArrayOf(0L, 350L, 180L, 550L) else longArrayOf(0L))
            .setContentIntent(
                PendingIntent.getActivity(
                    this,
                    921,
                    Intent(this, MainActivity::class.java),
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
            )

        if (settings.getBoolean("timer_notification_enabled", true) && !MainActivity.activityVisible) {
            notificationManager.notify(FINISH_NOTIFICATION_ID, builder.build())
        }
        if (settings.getBoolean("timer_sound_enabled", true) && !MainActivity.activityVisible) {
            LocalSoundPlayer.play(
                this,
                !rest,
                settings.getInt("completion_sound_volume", 55)
            )
        }
        stopForeground(true)
        stopSelf()
    }

    private fun recordPause(elapsed: Long) {
        try {
            val date = dateKey(System.currentTimeMillis())
            val prefs = getSharedPreferences(PREFS, MODE_PRIVATE)
            prefs.edit()
                .putInt(
                    "pomodoro_pause_count_$date",
                    prefs.getInt("pomodoro_pause_count_$date", 0) + 1
                )
                .putLong(
                    "pomodoro_pause_total_ms_$date",
                    prefs.getLong("pomodoro_pause_total_ms_$date", 0L) + elapsed
                )
                .apply()
        } catch (_: Exception) {
            // Preserve service stability if statistics cannot be written.
        }
    }

    private fun dateKey(wall: Long): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).apply {
            timeZone = AppTime.zone()
        }.format(Date(wall))

    private fun recordFocus(ms: Long, date: String) {
        try {
            val prefs = getSharedPreferences(PREFS, MODE_PRIVATE)
            val total = prefs.getLong("focus_remainder_ms_$date", 0L) + ms.coerceAtLeast(0L)
            val add = (total / 60000L).coerceAtMost(Int.MAX_VALUE.toLong()).toInt()
            val daily = prefs.getInt("focus_minutes_$date", 0).coerceAtLeast(0)
            val allTime = prefs.getInt("focus_total_minutes", 0).coerceAtLeast(0)
            val nextDaily = if (daily > Int.MAX_VALUE - add) Int.MAX_VALUE else daily + add
            val nextAllTime = if (allTime > Int.MAX_VALUE - add) Int.MAX_VALUE else allTime + add
            prefs.edit()
                .putLong("focus_remainder_ms_$date", total % 60000L)
                .putInt("focus_minutes_$date", nextDaily)
                .putInt("focus_total_minutes", nextAllTime)
                .commit()
            StudyWidgetProvider.updateAll(this)
        } catch (_: Exception) {
            // Keep timer completion independent from optional statistics writes.
        }
    }

    private fun recordStudyDay(date: String) {
        val prefs = getSharedPreferences(PREFS, MODE_PRIVATE)
        val last = prefs.getString("last_study_date", "")
        val days = TreeSet(prefs.getStringSet("study_days", TreeSet<String>()) ?: emptySet())
        days.add(date)
        if (date != last) {
            var streak = prefs.getInt("current_streak", 0)
            val yesterday = shiftDate(date, -1)
            if (last == yesterday) {
                streak++
            } else if (
                StreakPolicy.shouldApplyProtection(
                    prefs.getBoolean("streak_protection_enabled", false),
                    last,
                    date,
                    prefs.getString("streak_freeze_week", ""),
                    weekKey()
                )
            ) {
                streak++
                prefs.edit()
                    .putString("streak_freeze_week", weekKey())
                    .putString("streak_freeze_used_date", date)
                    .apply()
            } else {
                streak = 1
            }
            prefs.edit()
                .putInt("current_streak", streak)
                .putInt("longest_streak", maxOf(streak, prefs.getInt("longest_streak", 0)))
                .putString("last_study_date", date)
                .putStringSet("study_days", days)
                .commit()
        } else {
            prefs.edit().putStringSet("study_days", days).commit()
        }
        StudyWidgetProvider.updateAll(this)
    }

    private fun shiftDate(date: String, offset: Int): String {
        return try {
            val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply {
                timeZone = AppTime.zone()
            }
            val parsed = formatter.parse(date) ?: return ""
            val calendar = Calendar.getInstance(AppTime.zone())
            calendar.time = parsed
            calendar.add(Calendar.DAY_OF_YEAR, offset)
            formatter.format(calendar.time)
        } catch (_: Exception) {
            ""
        }
    }

    private fun weekKey(): String {
        val calendar = Calendar.getInstance(AppTime.zone()).apply {
            firstDayOfWeek = Calendar.MONDAY
            minimalDaysInFirstWeek = 4
        }
        var year = calendar.get(Calendar.YEAR)
        val week = calendar.get(Calendar.WEEK_OF_YEAR)
        val month = calendar.get(Calendar.MONTH)
        if (week == 1 && month == Calendar.DECEMBER) year++
        else if (week >= 52 && month == Calendar.JANUARY) year--
        return "$year-$week"
    }

    private fun build(title: String, body: String, alert: Boolean): Notification {
        val builder = if (Build.VERSION.SDK_INT >= 26) {
            Notification.Builder(this, CHANNEL)
        } else {
            Notification.Builder(this)
        }
        return builder.setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title)
            .setContentText(body)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setContentIntent(
                PendingIntent.getActivity(
                    this,
                    922,
                    Intent(this, MainActivity::class.java),
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
            )
            .build()
    }

    private fun format(ms: Long): String {
        val seconds = (ms / 1000L).coerceAtLeast(0L)
        return String.format(Locale.US, "%02d:%02d", seconds / 60L, seconds % 60L)
    }

    override fun onDestroy() {
        tick?.let(handler::removeCallbacks)
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
