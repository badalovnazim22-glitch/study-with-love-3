package com.studywithlove.app

import android.annotation.SuppressLint
import android.app.PendingIntent
import android.content.Intent
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import java.util.Locale

@android.annotation.TargetApi(24)
class StudyTimerTileService : TileService() {
    private val tileHandler = Handler(Looper.getMainLooper())
    private var tileTicker: Runnable? = null

    private fun remaining(): Long = FocusTimerController.remaining(this)

    override fun onStartListening() {
        super.onStartListening()
        updateTileLabel()
        tileTicker?.let(tileHandler::removeCallbacks)
        tileTicker = object : Runnable {
            override fun run() {
                updateTileLabel()
                if (remaining() > 0) tileHandler.postDelayed(this, 1000L)
            }
        }
        tileHandler.postDelayed(tileTicker!!, 1000L)
    }

    override fun onStopListening() {
        tileTicker?.let(tileHandler::removeCallbacks)
        tileTicker = null
        super.onStopListening()
    }

    private fun updateTileLabel() {
        val tile = qsTile ?: return
        val left = remaining()
        if (left > 0) {
            tile.label = "Фокус · ${format(left)}"
            tile.state = Tile.STATE_ACTIVE
        } else {
            val minutes = getSharedPreferences("study_progress", MODE_PRIVATE)
                .getInt("selected_study_minutes", 25).coerceAtLeast(1)
            tile.label = "Фокус · ${minutes} мин"
            tile.state = Tile.STATE_INACTIVE
        }
        tile.updateTile()
    }

    @SuppressLint("StartActivityAndCollapseDeprecated")
    override fun onClick() {
        super.onClick()
        try {
            val left = remaining()
            if (left <= 0) {
                val prefs = getSharedPreferences("study_progress", MODE_PRIVATE)
                val minutes = prefs.getInt("selected_study_minutes", 25).coerceIn(1, 600)
                FocusTimerController.startSegment(this, minutes * 60000L, false)
                val service = Intent(this, FocusTimerService::class.java)
                    .setAction(FocusTimerService.ACTION_START)
                    .putExtra("duration_ms", minutes * 60000L)
                    .putExtra("break", false)
                if (Build.VERSION.SDK_INT >= 26) startForegroundService(service) else startService(service)
            }

            val open = Intent(this, MainActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
                .putExtra("open_pomodoro_from_tile", true)
            if (Build.VERSION.SDK_INT >= 34) {
                val pending = PendingIntent.getActivity(
                    this,
                    925,
                    open,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                startActivityAndCollapse(pending)
            } else {
                startActivityAndCollapse(open)
            }

            val tile = qsTile
            if (tile != null) {
                tile.state = Tile.STATE_ACTIVE
                val displayTime = if (left > 0) left else getSharedPreferences(
                    "study_progress", MODE_PRIVATE
                ).getInt("selected_study_minutes", 25) * 60000L
                tile.label = "Фокус · ${format(displayTime)}"
                tile.updateTile()
            }
        } catch (_: Exception) {
            // Keep the system quick-settings panel responsive if timer launch fails.
        }
    }

    private fun format(ms: Long): String {
        val seconds = (ms / 1000L).coerceAtLeast(0L)
        return String.format(Locale.US, "%02d:%02d", seconds / 60L, seconds % 60L)
    }
}
