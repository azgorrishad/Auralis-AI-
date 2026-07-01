package com.auralis.domain.repository

import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    val isDarkThemeEnabled: Flow<Boolean>
    suspend fun setDarkThemeEnabled(enabled: Boolean)
}
