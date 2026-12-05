package com.studywithlove.app

import android.content.ContentValues
import android.content.Context
import android.content.SharedPreferences
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import org.json.JSONObject

/**
 * Local SQLite store for the weakness trainer, with one-time SharedPreferences migration.
 *
 * The database name, schema, preference key and Java-callable API are kept unchanged.
 */
class MistakeStore(context: Context) : SQLiteOpenHelper(
    context.applicationContext,
    DB_NAME,
    null,
    DB_VERSION
) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE $TABLE (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "topic TEXT NOT NULL," +
                "prompt TEXT NOT NULL," +
                "payload TEXT NOT NULL," +
                "updated_at INTEGER NOT NULL," +
                "UNIQUE(topic, prompt))"
        )
        db.execSQL("CREATE INDEX mistakes_updated_idx ON $TABLE(updated_at DESC)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // Versioned migrations belong here; v1 is the initial SQLite schema.
    }

    @Synchronized
    fun migrateLegacy(preferences: SharedPreferences) {
        if (preferences.getBoolean(MIGRATION_KEY, false)) return

        val db = writableDatabase
        db.beginTransaction()
        try {
            var now = System.currentTimeMillis()
            for ((key, value) in preferences.all) {
                if (!key.startsWith(LEGACY_PREFIX) || value !is String) continue
                val payload = value
                try {
                    val item = JSONObject(payload)
                    val topic = item.optString("topic", "")
                    val prompt = item.optString("prompt", "")
                    if (topic.isEmpty() || prompt.isEmpty()) continue

                    val values = ContentValues().apply {
                        put("topic", topic)
                        put("prompt", prompt)
                        put("payload", payload)
                        put("updated_at", now++)
                    }
                    db.insertWithOnConflict(
                        TABLE,
                        null,
                        values,
                        SQLiteDatabase.CONFLICT_REPLACE
                    )
                } catch (_: Exception) {
                    // Ignore malformed legacy entries, matching the original Java behavior.
                }
            }
            db.setTransactionSuccessful()
        } finally {
            db.endTransaction()
        }

        preferences.edit().putBoolean(MIGRATION_KEY, true).apply()
        trimToLatest100()
    }

    @Synchronized
    fun save(topic: String?, prompt: String?, payload: String?) {
        if (topic.isNullOrEmpty() || prompt.isNullOrEmpty() || payload == null) return

        val values = ContentValues().apply {
            put("topic", topic)
            put("prompt", prompt)
            put("payload", payload)
            put("updated_at", System.currentTimeMillis())
        }
        writableDatabase.insertWithOnConflict(
            TABLE,
            null,
            values,
            SQLiteDatabase.CONFLICT_REPLACE
        )
        trimToLatest100()
    }

    @Synchronized
    fun delete(topic: String?, prompt: String?) {
        if (topic == null || prompt == null) return
        writableDatabase.delete(
            TABLE,
            "topic=? AND prompt=?",
            arrayOf(topic, prompt)
        )
    }

    @Synchronized
    fun newestPayloads(limit: Int): List<String> {
        val result = ArrayList<String>()
        val cursor: Cursor = readableDatabase.query(
            TABLE,
            arrayOf("payload"),
            null,
            null,
            null,
            null,
            "updated_at DESC, id DESC",
            maxOf(1, minOf(100, limit)).toString()
        )
        cursor.use {
            while (it.moveToNext()) {
                result.add(it.getString(0))
            }
        }
        return result
    }

    private fun trimToLatest100() {
        writableDatabase.execSQL(
            "DELETE FROM $TABLE" +
                " WHERE id NOT IN (SELECT id FROM $TABLE" +
                " ORDER BY updated_at DESC, id DESC LIMIT 100)"
        )
    }

    private companion object {
        const val DB_NAME = "study_mistakes.db"
        const val DB_VERSION = 1
        const val TABLE = "mistakes"
        const val MIGRATION_KEY = "mistakes_sqlite_migrated"
        const val LEGACY_PREFIX = "mistake_"
    }
}
