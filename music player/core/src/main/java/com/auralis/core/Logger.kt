package com.auralis.core

import android.util.Log

object Logger {
    fun d(tag: String, message: String) { Log.d(tag, message) }
    fun e(tag: String, message: String, t: Throwable? = null) { Log.e(tag, message, t) }
    fun i(tag: String, message: String) { Log.i(tag, message) }
}
