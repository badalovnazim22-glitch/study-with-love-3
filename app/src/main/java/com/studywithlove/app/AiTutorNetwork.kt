package com.studywithlove.app

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build

/** Connectivity check shared by the AI tutor without retaining an Activity reference. */
object AiTutorNetwork {
    @JvmStatic
    fun hasValidatedConnection(context: Context): Boolean {
        return try {
            val manager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
                ?: return false
            if (Build.VERSION.SDK_INT >= 23) {
                val network = manager.activeNetwork
                val capabilities = network?.let { manager.getNetworkCapabilities(it) }
                capabilities?.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED) == true
            } else {
                @Suppress("DEPRECATION")
                val info = manager.activeNetworkInfo
                @Suppress("DEPRECATION")
                info?.isConnected == true
            }
        } catch (_: Exception) {
            false
        }
    }
    /** Reads and closes an HTTP response stream using UTF-8. */
    @JvmStatic
    fun readResponse(stream: java.io.InputStream?): String {
        if (stream == null) return "{}"
        stream.use { input ->
            val output = java.io.ByteArrayOutputStream()
            output.use { buffer ->
                val chunk = ByteArray(4096)
                while (true) {
                    val count = input.read(chunk)
                    if (count == -1) break
                    buffer.write(chunk, 0, count)
                }
                return buffer.toString(Charsets.UTF_8.name())
            }
        }
    }
}
