package com.auralis.audio.manager

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SessionRecoveryManager @Inject constructor() {
    fun saveSessionState(queue: List<Long>, currentPosition: Long) {
        // Implement persistent saving logic (e.g. DataStore)
    }

    fun restoreSessionState() {
        // Load last queue and position on cold start
    }
}
