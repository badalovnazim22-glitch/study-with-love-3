package com.studywithlove.app

import org.json.JSONObject

/** Parses the HTTP status and JSON body returned by the configured AI backend. */
object AiTutorResponseParser {
    data class Result(val answer: String?, val error: String?)

    @JvmStatic
    fun parse(status: Int, response: String?): Result {
        var json: JSONObject? = null
        try {
            json = JSONObject(response ?: "")
        } catch (_: Exception) {
            // Keep the same invalid-JSON handling as the former Activity code.
        }

        if (status !in 200..299) {
            val message = json?.optString("error", "Сервер вернул ошибку HTTP $status")
                ?: "Сервер вернул некорректный ответ (HTTP $status). Попробуй позже."
            return Result(null, message)
        }
        if (json == null) {
            return Result(null, "Сервер вернул ответ в неизвестном формате. Попробуй позже.")
        }
        val answer = json.optString("reply", "").trim()
        if (answer.isEmpty()) {
            return Result(null, "ИИ не прислал текстовый ответ. Попробуй ещё раз.")
        }
        return Result(answer, null)
    }
}
