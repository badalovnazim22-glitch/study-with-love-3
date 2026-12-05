package com.studywithlove.app

import android.content.Context
import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack

/** Короткие оригинальные звуковые сигналы, синтезируемые локально без сети и системного ToneGenerator. */
object LocalSoundPlayer {
    private const val RATE = 22050

    @JvmStatic
    fun play(context: Context?, focusFinished: Boolean, volumePercent: Int) {
        if (context == null) return
        val volume = (volumePercent / 100f).coerceIn(0f, 1f)
        val worker = Thread({
            val samples = create(focusFinished)
            var track: AudioTrack? = null
            try {
                track = AudioTrack(
                    AudioManager.STREAM_MUSIC,
                    RATE,
                    AudioFormat.CHANNEL_OUT_MONO,
                    AudioFormat.ENCODING_PCM_16BIT,
                    samples.size * 2,
                    AudioTrack.MODE_STATIC
                )
                if (track.state == AudioTrack.STATE_INITIALIZED) {
                    track.setVolume(volume)
                    track.write(samples, 0, samples.size)
                    track.play()
                    val duration = samples.size * 1000L / RATE
                    Thread.sleep(duration + 80L)
                }
            } catch (_: Exception) {
            } finally {
                track?.let { audioTrack ->
                    try {
                        if (audioTrack.playState == AudioTrack.PLAYSTATE_PLAYING) {
                            audioTrack.stop()
                        }
                    } catch (_: Exception) {
                    }
                    try {
                        audioTrack.release()
                    } catch (_: Exception) {
                    }
                }
            }
        }, "study-local-sound")
        worker.isDaemon = true
        worker.start()
    }

    private fun create(focus: Boolean): ShortArray {
        // Мягкая двух/трёхнотная мелодия с плавной атакой и затуханием.
        val notes = if (focus) intArrayOf(659, 784, 988) else intArrayOf(784, 988)
        val lengths = if (focus) intArrayOf(180, 190, 330) else intArrayOf(130, 230)
        val total = lengths.sumOf { it * RATE / 1000 }
        val output = ShortArray(total)
        var offset = 0

        for (n in notes.indices) {
            val count = lengths[n] * RATE / 1000
            for (i in 0 until count) {
                val t = i / RATE.toDouble()
                val edge = minOf(1.0, minOf(i / 500.0, (count - i) / 1100.0))
                val wave = kotlin.math.sin(2.0 * Math.PI * notes[n] * t) +
                    0.18 * kotlin.math.sin(4.0 * Math.PI * notes[n] * t)
                output[offset + i] = (maxOf(0.0, edge) * wave * 4800).toInt().toShort()
            }
            offset += count
        }
        return output
    }
}
