package com.studywithlove.app

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.DocumentsContract
import java.io.ByteArrayOutputStream
import java.io.FileInputStream
import java.io.InputStream
import java.io.OutputStream
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TreeSet
import org.json.JSONArray
import org.json.JSONObject

class WeeklyBackupReceiver : BroadcastReceiver() {
    companion object {
        private const val REQUEST = 947

        @JvmStatic
        fun schedule(context: Context) {
            val prefs = context.getSharedPreferences("study_progress", Context.MODE_PRIVATE)
            val intent = Intent(context, WeeklyBackupReceiver::class.java)
            val pending = PendingIntent.getBroadcast(
                context,
                REQUEST,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            val alarms = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
            if (!prefs.getBoolean("weekly_backup_enabled", false) ||
                prefs.getString("weekly_backup_tree_uri", "").isNullOrEmpty()
            ) {
                alarms.cancel(pending)
                pending.cancel()
                return
            }

            val next = Calendar.getInstance(AppTime.zone())
            next.set(Calendar.DAY_OF_WEEK, Calendar.SUNDAY)
            next.set(Calendar.HOUR_OF_DAY, 20)
            next.set(Calendar.MINUTE, 0)
            next.set(Calendar.SECOND, 0)
            next.set(Calendar.MILLISECOND, 0)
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
        val prefs = context.getSharedPreferences("study_progress", Context.MODE_PRIVATE)
        if (!prefs.getBoolean("weekly_backup_enabled", false)) {
            schedule(context)
            return
        }

        val raw = prefs.getString("weekly_backup_tree_uri", "")
        try {
            val treeUri = Uri.parse(raw)
            val treeId = DocumentsContract.getTreeDocumentId(treeUri)
            val parent = DocumentsContract.buildDocumentUriUsingTree(treeUri, treeId)
            val stamp = SimpleDateFormat("yyyy-MM-dd_HH-mm", Locale.US).format(Date())
            val file = DocumentsContract.createDocument(
                context.contentResolver,
                parent,
                "application/json",
                "Study_with_Love_backup_${stamp}.json"
            ) ?: throw Exception("Cannot create backup file")

            val root = JSONObject()
            val data = JSONObject()
            val photos = JSONObject()
            root.put("app", "Study with Love")
            root.put("version", 2)

            val all = prefs.all
            for ((key, value) in all) {
                if (key.startsWith("timer_service_") || key.startsWith("topic_photo_")) continue
                if (value is Set<*>) {
                    val array = JSONArray()
                    for (item in value) array.put(item.toString())
                    data.put(key, array)
                } else {
                    data.put(key, value)
                }
            }

            val suffixes = TreeSet<String>()
            for (key in all.keys) {
                when {
                    key.startsWith("topic_photo_file_") -> suffixes.add(key.substring(17))
                    key.startsWith("topic_photo_") -> suffixes.add(key.substring(12))
                }
            }

            for (suffix in suffixes) {
                val path = prefs.getString("topic_photo_file_$suffix", "")
                val uri = prefs.getString("topic_photo_$suffix", "")
                var input: InputStream? = null
                try {
                    input = when {
                        !path.isNullOrEmpty() -> FileInputStream(path)
                        !uri.isNullOrEmpty() -> context.contentResolver.openInputStream(Uri.parse(uri))
                        else -> null
                    }
                    if (input == null) continue
                    val bytes = ByteArrayOutputStream()
                    val buffer = ByteArray(8192)
                    while (true) {
                        val count = input.read(buffer)
                        if (count == -1) break
                        bytes.write(buffer, 0, count)
                    }
                    photos.put(
                        suffix,
                        android.util.Base64.encodeToString(
                            bytes.toByteArray(),
                            android.util.Base64.NO_WRAP
                        )
                    )
                } finally {
                    try {
                        input?.close()
                    } catch (_: Exception) {
                        // Ignore close failures, matching the previous implementation.
                    }
                }
            }

            root.put("data", data)
            root.put("topic_photos", photos)
            val output: OutputStream? = context.contentResolver.openOutputStream(file, "wt")
            output.use { stream ->
                if (stream == null) throw Exception("Cannot open backup file")
                stream.write(root.toString(2).toByteArray(Charsets.UTF_8))
                stream.flush()
            }
            prefs.edit()
                .putLong("weekly_backup_last_success", System.currentTimeMillis())
                .remove("weekly_backup_last_error")
                .apply()
        } catch (error: Exception) {
            prefs.edit()
                .putString(
                    "weekly_backup_last_error",
                    error.message ?: "Ошибка резервной копии"
                )
                .apply()
        }
        schedule(context)
    }
}
