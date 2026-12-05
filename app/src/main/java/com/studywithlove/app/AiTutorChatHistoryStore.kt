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

    /** Adds a chat message using the same role/content shape used by the API. */
    @JvmStatic
    fun appendMessage(history: MutableList<JSONObject>, role: String, content: String): Boolean {
        if (role != "user" && role != "model") return false
        return try {
            history.add(JSONObject().put("role", role).put("content", content))
            true
        } catch (_: Exception) {
            false
        }
    }

    /**
     * Removes and returns a final unanswered user message after restoring a chat.
     * Such a message represents an interrupted request and must be offered for retry,
     * not sent as part of the next conversation context.
     */
    @JvmStatic
    fun takeInterruptedQuestion(history: MutableList<JSONObject>): String? {
        val last = history.lastOrNull() ?: return null
        if (last.optString("role", "") != "user") return null
        history.removeAt(history.lastIndex)
        return last.optString("content", "").takeIf { it.isNotEmpty() }
    }

    /**
     * Removes the final user message, optionally only when its content matches.
     * Returns false when the history does not end with the expected user message.
     */
    @JvmStatic
    fun removeLastUserMessage(history: MutableList<JSONObject>, expectedContent: String?): Boolean {
        val last = history.lastOrNull() ?: return false
        if (last.optString("role", "") != "user") return false
        if (expectedContent != null && last.optString("content", "") != expectedContent) return false
        history.removeAt(history.lastIndex)
        return true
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
