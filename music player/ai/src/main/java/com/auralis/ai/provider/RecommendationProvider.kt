package com.auralis.ai.provider

import com.auralis.domain.model.Song
import kotlinx.coroutines.flow.Flow

interface RecommendationProvider {
    fun getRecommendations(currentSong: Song): Flow<List<Song>>
}
