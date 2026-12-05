package com.studywithlove.app

import android.app.AlarmManager
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build

class ReminderReceiver : BroadcastReceiver() {
    companion object {
        const val CHANNEL = "study_reminders"

        private fun tr(lang: String?, ru: String, en: String, az: String): String =
            if (lang == "en") en else if (lang == "az") az else ru
    }

    override fun onReceive(context: Context, intent: Intent?) {
        intent ?: return
        var message = intent.getStringExtra("message")
        val action = intent.action ?: ""
        val studyReminder = action.startsWith("study_reminder_")
        val notificationId = intent.getIntExtra("id", 1)
        val prefs = context.getSharedPreferences("study_progress", Context.MODE_PRIVATE)
        val retry = intent.getBooleanExtra("repeat_retry", false)
        val scheduledAt = intent.getLongExtra("scheduled_at", System.currentTimeMillis())

        if (retry && prefs.getLong("reminder_opened_at_$notificationId", 0L) >= scheduledAt) return

        if (studyReminder && !retry) {
            if (MainActivity.activityVisible) {
                prefs.edit().putLong("reminder_opened_at_$notificationId", System.currentTimeMillis()).apply()
            } else {
                prefs.edit()
                    .putInt("pending_reminder_id", notificationId)
                    .putLong("pending_reminder_at", scheduledAt)
                    .apply()
            }
        }

        if (studyReminder && !retry) {
            val repeat = prefs.getInt("reminder_repeat_minutes", 0)
            if (repeat > 0) {
                val again = Intent(context, ReminderReceiver::class.java)
                    .setAction("study_reminder_retry_$notificationId")
                    .putExtra("id", notificationId)
                    .putExtra("message", message)
                    .putExtra("repeat_retry", true)
                    .putExtra("scheduled_at", scheduledAt)
                val retryPi = PendingIntent.getBroadcast(
                    context,
                    notificationId + 200000,
                    again,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                val alarms = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
                val at = System.currentTimeMillis() + repeat * 60000L
                if (Build.VERSION.SDK_INT >= 23) {
                    alarms.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, retryPi)
                } else {
                    alarms.set(AlarmManager.RTC_WAKEUP, at, retryPi)
                }
            }

            val tone = prefs.getString("reminder_tone", "soft")
            val lang = prefs.getString("app_language", "ru")
            message = when (tone) {
                "strict" -> tr(
                    lang,
                    "Пора открыть приложение и выполнить запланированное занятие.",
                    "Open the app and complete your planned study session.",
                    "Açıq tətbiqi və planlaşdırdığın dərs məşğələsini yerinə yetir."
                )
                "neutral" -> tr(
                    lang,
                    "Напоминание об учёбе: можно начать запланированное занятие.",
                    "Study reminder: you can start your planned session.",
                    "Dərs xatırlatması: planlaşdırdığın məşğələyə başlaya bilərsən."
                )
                else -> tr(
                    lang,
                    "Небольшое напоминание 🌸 Если удобно, удели время учёбе.",
                    "A gentle reminder 🌸 If it works for you, spend a little time studying.",
                    "Kiçik xatırlatma 🌸 Uyğundursa, bir az dərsə vaxt ayır."
                )
            }
        }

        if (MainActivity.showForegroundReminder(message)) {
            MainActivity.scheduleReminders(context)
            return
        }

        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= 26) {
            manager.createNotificationChannel(
                NotificationChannel(
                    CHANNEL,
                    tr(
                        prefs.getString("app_language", "ru"),
                        "Напоминания об учёбе",
                        "Study reminders",
                        "Dərs xatırlatmaları"
                    ),
                    NotificationManager.IMPORTANCE_DEFAULT
                )
            )
        }

        val open = Intent(context, MainActivity::class.java)
        if (studyReminder) open.putExtra("opened_reminder_id", notificationId)
        val pi = PendingIntent.getActivity(
            context,
            0,
            open,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val builder = if (Build.VERSION.SDK_INT >= 26) {
            Notification.Builder(context, CHANNEL)
        } else {
            Notification.Builder(context)
        }
        builder.setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Study with Love 🌸")
            .setContentText(
                message ?: tr(
                    prefs.getString("app_language", "ru"),
                    "Пора немного позаниматься!",
                    "Time for a little study session!",
                    "Bir az dərs vaxtıdır!"
                )
            )
            .setAutoCancel(true)
            .setContentIntent(pi)
        manager.notify(notificationId, builder.build())
        MainActivity.scheduleReminders(context)
    }
}
