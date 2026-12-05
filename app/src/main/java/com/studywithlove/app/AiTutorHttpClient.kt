package com.studywithlove.app

import org.json.JSONObject
import java.io.OutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.net.SocketTimeoutException
import java.nio.charset.StandardCharsets

/**
 * HTTP transport for the AI tutor. UI state and request lifecycle remain in AiTutorActivity.
 */
object AiTutorHttpClient {
    data class Result(val answer: String?, val error: String?)

    @JvmStatic
    fun post(
        endpoint: String,
        payload: JSONObject,
        onConnectionChanged: (HttpURLConnection?) -> Unit,
        shouldContinue: () -> Boolean,
        isDestroyed: () -> Boolean
    ): Result? {
        var connection: HttpURLConnection? = null
        try {
            val url = URL(endpoint)
            require(url.protocol.equals("https", ignoreCase = true)) {
                "Адрес сервера должен начинаться с https://"
            }
            connection = url.openConnection() as HttpURLConnection
            if (!shouldContinue()) return null
            onConnectionChanged(connection)
            connection.requestMethod = "POST"
            connection.connectTimeout = 15_000
            connection.readTimeout = 60_000
            connection.doOutput = true
            connection.useCaches = false
            connection.setRequestProperty("Accept", "application/json")
            connection.setRequestProperty("Content-Type", "application/json; charset=utf-8")
            val bytes = payload.toString().toByteArray(StandardCharsets.UTF_8)
            connection.setFixedLengthStreamingMode(bytes.size)
            connection.outputStream.use { output: OutputStream -> output.write(bytes) }
            val status = connection.responseCode
            val stream = if (status in 200..299) connection.inputStream else connection.errorStream
            val response = stream?.bufferedReader(StandardCharsets.UTF_8)?.use { it.readText() } ?: ""
            val parsed = AiTutorResponseParser.parse(status, response)
            return Result(parsed.answer, parsed.error)
        } catch (e: SocketTimeoutException) {
            return Result(null, "ИИ отвечает слишком долго. Попробуй ещё раз чуть позже.")
        } catch (e: Exception) {
            val message = e.message ?: e.javaClass.simpleName
            return Result(null, if (isDestroyed()) "Запрос отменён." else "Ошибка запроса: $message")
        } finally {
            onConnectionChanged(null)
            connection?.disconnect()
        }
    }
}
