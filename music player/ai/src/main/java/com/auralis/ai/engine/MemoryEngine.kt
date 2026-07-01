package com.auralis.ai.engine

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MemoryEngine @Inject constructor() {
    fun rememberUserPreference() {}
    fun getRecentPlays(): List<Long> = emptyList()
}
