package com.studywithlove.app

import android.content.SharedPreferences
import org.json.JSONArray
import org.json.JSONObject

/** Persistence and validation for the AI tutor's optional on-device conversation history. */
object AiTutorChatHistoryStore {
    @JvmStatic
    fun decode(serialized: String?): List<JSONObject> {
        if (serialized.isNullOrEmpty()) return emptyList()
        return try {
            val array = JSONArray(serialized)
            buildList {
                for (index in 0 until array.length()) {
                    val item = array.optJSONObject(index) ?: continue
                    val role = item.optString("role", "")
                    val content = item.optString("content", "")
                    if ((role == "user" || role == "model") && content.isNotEmpty()) {
                        add(item)
                    }
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    @JvmStatic
    fun saveIfEnabled(
        preferences: SharedPreferences,
        history: List<JSONObject>,
        studyContext: String?,
        offlineFallback: String?
    ) {
        if (!preferences.getBoolean("save_chat_history", false)) return
        val array = JSONArray()
        history.forEach(array::put)
        preferences.edit()
            .putString("saved_chat_history", array.toString())
            .putString("saved_study_context", studyContext ?: "")
            .putString("saved_offline_fallback", offlineFallback ?: "")
            .apply()
    }
}
