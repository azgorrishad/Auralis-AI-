package com.auralis.domain.usecase

import com.auralis.domain.model.Song
import com.auralis.domain.repository.AudioRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetLocalSongsUseCase @Inject constructor(
    private val audioRepository: AudioRepository
) {
    operator fun invoke(): Flow<List<Song>> = audioRepository.getLocalSongs()
}
