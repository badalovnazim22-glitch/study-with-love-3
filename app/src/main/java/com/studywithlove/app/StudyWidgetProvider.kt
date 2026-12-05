package com.studywithlove.app

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import java.util.Calendar
import java.util.Locale
import java.util.TreeSet

class StudyWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        for (id in ids) update(context, manager, id)
    }

    override fun onReceive(context: Context, intent: Intent?) {
        super.onReceive(context, intent)
        val action = intent?.action
        if (action == Intent.ACTION_DATE_CHANGED ||
            action == Intent.ACTION_TIME_CHANGED ||
            action == Intent.ACTION_TIMEZONE_CHANGED
        ) {
            updateAll(context)
        }
    }

    companion object {
        @JvmStatic
        fun updateAll(context: Context) {
            val manager = AppWidgetManager.getInstance(context)
            val ids = manager.getAppWidgetIds(ComponentName(context, StudyWidgetProvider::class.java))
            for (id in ids) update(context, manager, id)
        }

        private fun streak(prefs: android.content.SharedPreferences): Int {
            val last = prefs.getString("last_study_date", "")
            if (last.isNullOrEmpty()) return 0
            return try {
                val today = LocalDate.now(java.time.ZoneId.of(AppTime.zone().id))
                val gap = ChronoUnit.DAYS.between(LocalDate.parse(last), today)
                if (gap == 0L || gap == 1L ||
                    (gap == 2L && weekKey() != prefs.getString("streak_freeze_week", ""))
                ) {
                    prefs.getInt("current_streak", 0)
                } else {
                    0
                }
            } catch (_: Exception) {
                0
            }
        }

        private fun dayWord(number: Int, language: String?): String {
            if (language == "en") return if (number == 1) "day" else "days"
            if (language == "az") return "gün"
            val x = kotlin.math.abs(number) % 10
            val y = kotlin.math.abs(number) % 100
            return when {
                x == 1 && y != 11 -> "день"
                x in 2..4 && (y < 12 || y > 14) -> "дня"
                else -> "дней"
            }
        }

        private fun tr(language: String?, ru: String, en: String, az: String): String =
            if (language == "en") en else if (language == "az") az else ru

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

        private fun update(context: Context, manager: AppWidgetManager, id: Int) {
            val prefs = context.getSharedPreferences("study_progress", Context.MODE_PRIVATE)
            val views = RemoteViews(context.packageName, R.layout.study_widget)
            val language = prefs.getString("app_language", "ru")
            val currentStreak = streak(prefs)
            views.setTextViewText(
                R.id.widget_streak,
                currentStreak.toString() + " " + dayWord(currentStreak, language) +
                    if (language == "en") " in a row" else if (language == "az") " ardıcıl" else " подряд"
            )

            var date = prefs.getString("exam_date", "")
            var title = prefs.getString(
                "exam_title",
                tr(language, "До экзамена", "Until exam", "İmtahana qədər")
            )
            try {
                val goalIds = TreeSet(
                    prefs.getStringSet("exam_goal_ids", TreeSet<String>()) ?: emptySet()
                )
                var selectedId = prefs.getString("exam_main_goal_id", "")
                if (selectedId.isNullOrEmpty() && goalIds.isNotEmpty()) {
                    selectedId = goalIds.first()
                }
                if (!selectedId.isNullOrEmpty()) {
                    date = prefs.getString("exam_goal_date_$selectedId", date)
                    title = prefs.getString("exam_goal_title_$selectedId", title)
                }
            } catch (_: Exception) {
                // Fall back to the legacy single-exam fields.
            }

            var left = tr(
                language,
                "Добавь дату экзамена",
                "Add an exam date",
                "İmtahan tarixi əlavə et"
            )
            try {
                val days = ChronoUnit.DAYS.between(
                    LocalDate.now(AppTime.zone().toZoneId()),
                    LocalDate.parse(date.orEmpty())
                )
                left = if (days >= 0L) {
                    tr(language, "До ", "Until ", "") + " " + title + ": " + days + " " +
                        tr(language, "дн.", "days", "gün")
                } else {
                    tr(language, "Экзамен прошёл", "Exam has passed", "İmtahan keçib")
                }
            } catch (_: Exception) {
                // Keep the add-exam-date fallback when no valid date is configured.
            }
            views.setTextViewText(R.id.widget_exam, left)

            val open = Intent(context, MainActivity::class.java)
            val openPending = PendingIntent.getActivity(
                context,
                930,
                open,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widget_root, openPending)

            val focus = Intent(context, MainActivity::class.java)
                .setAction("com.studywithlove.app.SHORTCUT_FOCUS")
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
            val focusPending = PendingIntent.getActivity(
                context,
                931,
                focus,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widget_focus, focusPending)
            manager.updateAppWidget(id, views)
        }
    }
}
