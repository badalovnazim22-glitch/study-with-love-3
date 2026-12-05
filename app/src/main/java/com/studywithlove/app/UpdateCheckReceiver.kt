package com.studywithlove.app

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class UpdateCheckReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val pendingResult = goAsync()
        AppUpdater.checkAndNotify(context.applicationContext, pendingResult::finish)
    }
}
