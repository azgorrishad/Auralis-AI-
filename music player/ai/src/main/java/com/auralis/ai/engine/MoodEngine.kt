package com.auralis.ai.engine

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MoodEngine @Inject constructor() {
    fun detectMood(): String = "Upbeat"
}
