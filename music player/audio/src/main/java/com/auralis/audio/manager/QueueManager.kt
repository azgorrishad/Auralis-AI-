package com.auralis.audio.manager

import com.auralis.domain.model.Song
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@Singleton
class QueueManager @Inject constructor() {
    private val _queue = MutableStateFlow<List<Song>>(emptyList())
    val queue: StateFlow<List<Song>> = _queue
    fun setQueue(songs: List<Song>) { _queue.value = songs }
}
