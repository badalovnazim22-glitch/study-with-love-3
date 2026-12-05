package com.studywithlove.app

import android.Manifest
import android.app.AlarmManager
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.Map
import java.util.Set
import java.util.TreeSet

class WeeklyReportReceiver : BroadcastReceiver() {
    companion object {
        private const val CHANNEL = "weekly_report"
        private const val SCHEDULE_REQUEST = 940
        private const val OPEN_REQUEST = 941
        private const val NOTIFICATION_ID = 942

        private fun tr(lang: String?, ru: String, en: String, az: String): String =
            if (lang == "en") en else if (lang == "az") az else ru

        @JvmStatic
        fun schedule(context: Context) {
            val prefs = context.getSharedPreferences("study_progress", 0)
            val alarms = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
            val intent = Intent(context, WeeklyReportReceiver::class.java)
            val pending = PendingIntent.getBroadcast(
                context,
                SCHEDULE_REQUEST,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            if (!prefs.getBoolean("weekly_report_enabled", true)) {
                alarms.cancel(pending)
                pending.cancel()
                return
            }

            val next = Calendar.getInstance(AppTime.zone())
            next.set(Calendar.DAY_OF_WEEK, Calendar.SUNDAY)
            next.set(Calendar.HOUR_OF_DAY, 19)
            next.set(Calendar.MINUTE, 0)
            next.set(Calendar.SECOND, 0)
            if (next.timeInMillis <= System.currentTimeMillis()) {
                next.add(Calendar.WEEK_OF_YEAR, 1)
            }
            if (Build.VERSION.SDK_INT >= 23) {
                if (Build.VERSION.SDK_INT < 31 || alarms.canScheduleExactAlarms()) {
                    alarms.setExactAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP, next.timeInMillis, pending
                    )
                } else {
                    alarms.setAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP, next.timeInMillis, pending
                    )
                }
            } else {
                alarms.setExact(AlarmManager.RTC_WAKEUP, next.timeInMillis, pending)
            }
        }
    }

    override fun onReceive(context: Context, intent: Intent?) {
        val prefs = context.getSharedPreferences("study_progress", 0)
        if (!prefs.getBoolean("weekly_report_enabled", true)) return

        val lang = prefs.getString("app_language", "ru")
        var minutes = 0
        var topics = 0
        val calendar = Calendar.getInstance(AppTime.zone())
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply {
            timeZone = AppTime.zone()
        }
        var bestMinutes = 0
        var bestDay = "—"
        val dayName = SimpleDateFormat(
            "EEEE",
            when (lang) {
                "en" -> Locale.ENGLISH
                "az" -> Locale("az")
                else -> Locale("ru")
            }
        ).apply { timeZone = AppTime.zone() }

        for (offset in 0 until 7) {
            val day = calendar.clone() as Calendar
            day.add(Calendar.DAY_OF_YEAR, -offset)
            val dayMinutes = prefs.getInt("focus_minutes_${dateFormat.format(day.time)}", 0)
            minutes += dayMinutes
            if (dayMinutes > bestMinutes) {
                bestMinutes = dayMinutes
                bestDay = dayName.format(day.time)
            }
        }

        val history: Set<String> = prefs.getStringSet("study_days", TreeSet<String>()) ?: emptySet()
        val days = TreeSet<String>()
        for (day in history) {
            try {
                val parser = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply {
                    timeZone = AppTime.zone()
                }
                val parsed: Date = parser.parse(day) ?: continue
                val age = System.currentTimeMillis() - parsed.time
                if (System.currentTimeMillis() >= parsed.time && age < 7L * 86400000L) {
                    days.add(day)
                }
            } catch (_: Exception) {
                // Ignore malformed legacy date entries, as the Java implementation did.
            }
        }

        for (entry in prefs.all.entries) {
            if (entry.key.startsWith("topic_completed_at_")) {
                val timestamp = entry.value as? Long ?: 0L
                if (timestamp > 0L && System.currentTimeMillis() - timestamp < 7L * 86400000L) {
                    topics++
                }
            }
        }

        if (Build.VERSION.SDK_INT >= 33 &&
            context.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            schedule(context)
            return
        }

        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= 26) {
            manager.createNotificationChannel(
                NotificationChannel(
                    CHANNEL,
                    tr(lang, "Недельный отчёт", "Weekly report", "Həftəlik hesabat"),
                    NotificationManager.IMPORTANCE_DEFAULT
                )
            )
        }

        val builder = if (Build.VERSION.SDK_INT >= 26) {
            Notification.Builder(context, CHANNEL)
        } else {
            Notification.Builder(context)
        }
        val open = Intent(context, MainActivity::class.java)
        val openPending = PendingIntent.getActivity(
            context,
            OPEN_REQUEST,
            open,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val content = tr(lang, "Фокус: ", "Focus: ", "Fokus: ") +
            minutes + tr(lang, " мин · ", " min · ", " dəq · ") +
            days.size + tr(lang, " учебных дней · лучший день: ", " study days · best day: ", " dərs günü · ən yaxşı gün: ") +
            bestDay
        val expanded = tr(lang, "За неделю: ", "This week: ", "Bu həftə: ") +
            minutes + tr(lang, " минут по таймеру, ", " minutes of focus, ", " dəqiqə fokus, ") +
            days.size + tr(lang, " учебных дней и ", " study days and ", " dərs günü və ") +
            topics + tr(
                lang,
                " завершённых тем. Самый продуктивный день: ",
                " completed topics. Most productive day: ",
                " tamamlanmış mövzu. Ən məhsuldar gün: "
            ) + bestDay + " (" + bestMinutes + tr(
                lang,
                " мин). Ты молодец — каждый шаг важен!",
                " min). Great job — every step matters!",
                " dəq). Əla iş — hər addım vacibdir!"
            )

        builder.setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(
                tr(
                    lang,
                    "Твоя неделя в Study with Love 🌸",
                    "Your week in Study with Love 🌸",
                    "Study with Love-da həftən 🌸"
                )
            )
            .setContentText(content)
            .setStyle(Notification.BigTextStyle().bigText(expanded))
            .setContentIntent(openPending)
            .setAutoCancel(true)
        manager.notify(NOTIFICATION_ID, builder.build())
        schedule(context)
    }
}
