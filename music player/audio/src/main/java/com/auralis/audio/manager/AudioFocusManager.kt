package com.auralis.audio.manager

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AudioFocusManager @Inject constructor() {
    fun requestFocus(): Boolean = true
    fun abandonFocus() {}
}
