package com.auralis.monitoring

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PerformanceWatchdog @Inject constructor() {
    fun checkHealth() { /* Check CPU, Memory, audio latency */ }
}
