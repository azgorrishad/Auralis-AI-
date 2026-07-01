package com.auralis.audio.manager

import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@Singleton
class CrossfadeManager @Inject constructor() {
    private val _crossfadeDuration = MutableStateFlow(2000L)
    val crossfadeDuration: StateFlow<Long> = _crossfadeDuration

    fun setCrossfadeDuration(durationMs: Long) {
        _crossfadeDuration.value = durationMs
    }

    suspend fun applyCrossfade(volumeSetter: (Float) -> Unit) {
        // Simplistic crossfade simulation
        val steps = 20
        val stepDuration = _crossfadeDuration.value / steps
        for (i in 0..steps) {
            volumeSetter(i / steps.toFloat())
            delay(stepDuration)
        }
    }
}
