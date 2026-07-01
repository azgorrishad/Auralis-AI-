package com.auralis.audio.manager

import android.media.audiofx.BassBoost
import android.media.audiofx.Equalizer
import android.media.audiofx.LoudnessEnhancer
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EqualizerManager @Inject constructor() {
    private var equalizer: Equalizer? = null
    private var bassBoost: BassBoost? = null
    private var loudnessEnhancer: LoudnessEnhancer? = null

    fun attach(audioSessionId: Int) {
        equalizer = Equalizer(0, audioSessionId).apply { enabled = true }
        bassBoost = BassBoost(0, audioSessionId).apply { enabled = true }
        loudnessEnhancer = LoudnessEnhancer(audioSessionId).apply { enabled = true }
    }

    fun setBandLevel(band: Short, level: Short) {
        equalizer?.setBandLevel(band, level)
    }

    fun setBassBoost(strength: Short) {
        bassBoost?.setStrength(strength)
    }

    fun setLoudness(gain: Int) {
        loudnessEnhancer?.setTargetGain(gain)
    }

    fun release() {
        equalizer?.release()
        bassBoost?.release()
        loudnessEnhancer?.release()
    }
}
