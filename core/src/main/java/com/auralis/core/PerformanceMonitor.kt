package com.auralis.core

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PerformanceMonitor @Inject constructor() {
    fun trackLatency(tag: String, block: () -> Unit) {
        val start = System.currentTimeMillis()
        block()
        val end = System.currentTimeMillis()
        Logger.d(tag, "Operation took $end ms")
    }
}
