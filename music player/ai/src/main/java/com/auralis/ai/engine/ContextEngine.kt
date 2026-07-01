package com.auralis.ai.engine

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ContextEngine @Inject constructor() {
    fun getCurrentContext(): String = "NORMAL"
}
