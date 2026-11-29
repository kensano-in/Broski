package com.verlyn.audio.audio

import android.os.Handler
import android.os.SystemClock

/** One scheduled wakeup followed by a 10-second fade; no idle polling. */
class SleepTimerController(
    private val handler: Handler,
    private val setVolume: (Int) -> Unit,
    private val onComplete: () -> Unit,
    private val clock: () -> Long = SystemClock::elapsedRealtime
) {
    private var task: Runnable? = null
    private var endsAt = 0L
    private var originalVolume = -1

    fun schedule(minutes: Int, volume: Int) {
        cancel(false)
        if (minutes <= 0) return
        originalVolume = volume.coerceAtLeast(0)
        endsAt = clock() + minutes * 60_000L
        val timer = object : Runnable {
            override fun run() {
                val remaining = endsAt - clock()
                when {
                    remaining > 10_000L -> handler.postDelayed(this, remaining - 10_000L)
                    remaining > 0L -> {
                        val elapsed = (10_000L - remaining).coerceIn(0L, 10_000L)
                        val step = (elapsed / 1_000L).toInt().coerceIn(0, 10)
                        setVolume((originalVolume * (10 - step) / 10f).toInt())
                        handler.postDelayed(this, minOf(1_000L, remaining))
                    }
                    else -> {
                        task = null
                        endsAt = 0L
                        onComplete()
                    }
                }
            }
        }
        task = timer
        handler.postDelayed(timer, maxOf(1L, endsAt - clock() - 10_000L))
    }

    fun cancel(restoreVolume: Boolean = false) {
        task?.let(handler::removeCallbacks)
        task = null
        endsAt = 0L
        if (restoreVolume && originalVolume >= 0) setVolume(originalVolume)
        originalVolume = -1
    }

    fun isActive(): Boolean = task != null
    fun savedVolume(): Int = originalVolume
}
