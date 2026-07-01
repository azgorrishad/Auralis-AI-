package com.auralis.core.error

import com.auralis.core.Logger
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ErrorManager @Inject constructor() {
    fun handleError(throwable: Throwable, tag: String = "ErrorManager") {
        Logger.e(tag, "Handled error: ", throwable)
    }
}
