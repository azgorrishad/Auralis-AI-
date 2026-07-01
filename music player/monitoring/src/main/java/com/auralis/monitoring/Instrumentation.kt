package com.auralis.monitoring

import com.auralis.core.Logger
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class Instrumentation @Inject constructor() {
    fun logEvent(event: String, params: Map<String, Any>? = null) {
        Logger.d("Instrumentation", "Event: $event, Params: $params")
    }
}
