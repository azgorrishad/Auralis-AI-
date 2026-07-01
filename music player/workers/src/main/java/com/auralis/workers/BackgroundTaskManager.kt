package com.auralis.workers

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BackgroundTaskManager @Inject constructor() {
    fun scheduleCleanup() {}
    fun scheduleCompression() {}
}
