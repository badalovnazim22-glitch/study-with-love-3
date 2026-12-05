package com.studywithlove.app

import org.json.JSONArray
import org.json.JSONObject

/**
 * Builds the compact, recent-turn payload sent by AiTutorActivity.
 * Kept separate so request-history rules can be tested without an Activity.
 */
object AiTutorRequestBuilder {
    private const val MAX_HISTORY_ITEMS = 8
    private const val MAX_ITEM_CHARS = 7800
    private const val MAX_HISTORY_CHARS = 28000
    private const val MAX_STUDY_CONTEXT_CHARS = 1000

    @JvmStatic
    fun buildPayload(history: List<JSONObject>, studyContext: String?): JSONObject {
        val payloadMessages = JSONArray()
        var start = (history.size - MAX_HISTORY_ITEMS).coerceAtLeast(0)
        while (start < history.size - 1 && history[start].optString("role") != "user") {
            start++
        }

        // Keep complete recent turns and stay below the Worker history limit.
        while (start + 2 < history.size) {
            var chars = 0
            for (i in start until history.size) {
                val value = history[i].optString("content", "")
                chars += minOf(value.length, MAX_ITEM_CHARS)
                if (i == history.size - 1 &&
                    history[i].optString("role") == "user" &&
                    !studyContext.isNullOrEmpty()
                ) {
                    chars += minOf(MAX_STUDY_CONTEXT_CHARS, studyContext.length) + 120
                }
            }
            if (chars <= MAX_HISTORY_CHARS) break
            start += 2
            while (start < history.size - 1 && history[start].optString("role") != "user") {
                start++
            }
        }

        for (i in start until history.size) {
            val item = history[i]
            val role = item.optString("role", "user")
            var content = item.optString("content", "")
            if (content.length > MAX_ITEM_CHARS) {
                content = content.substring(content.length - MAX_ITEM_CHARS)
            }
            if (i == history.size - 1 && role == "user" && !studyContext.isNullOrEmpty()) {
                val context = if (studyContext.length > MAX_STUDY_CONTEXT_CHARS) {
                    studyContext.substring(0, MAX_STUDY_CONTEXT_CHARS)
                } else {
                    studyContext
                }
                val contextualQuestion = "Учебный контекст: $context\n" +
                    "Учитывай его в объяснении, но не выдумывай данные.\nВопрос: $content"
                if (contextualQuestion.length <= MAX_ITEM_CHARS) {
                    content = contextualQuestion
                }
            }
            val outgoing = JSONObject()
            try {
                outgoing.put("role", role)
                outgoing.put("content", content)
                payloadMessages.put(outgoing)
            } catch (_: Exception) {
                // Preserve the Activity's best-effort payload behavior.
            }
        }

        val payload = JSONObject()
        try {
            payload.put("messages", payloadMessages)
        } catch (_: Exception) {
            // JSONObject is still returned if a platform implementation rejects the value.
        }
        return payload
    }
}
