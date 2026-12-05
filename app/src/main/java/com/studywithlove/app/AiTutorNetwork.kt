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
}
