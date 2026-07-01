package com.auralis.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.auralis.audio.controller.PlayerController
import com.auralis.domain.model.Song
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class PlayerViewModel @Inject constructor(
    private val playerController: PlayerController
) : ViewModel() {
    val isPlaying: StateFlow<Boolean> = playerController.isPlaying

    fun play(song: Song) = playerController.play(song)
    fun pause() = playerController.pause()
    fun resume() = playerController.resume()
    fun next() = playerController.next()
    fun previous() = playerController.previous()
}
