package com.auralis.domain.repository

import com.auralis.domain.model.Song
import kotlinx.coroutines.flow.Flow

interface AudioRepository {
    fun getLocalSongs(): Flow<List<Song>>
    suspend fun scanMediaStore()
}
