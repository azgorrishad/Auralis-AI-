package com.auralis.app.di

import com.auralis.app.config.AppApiKeyProvider
import com.auralis.core.config.ApiKeyProvider
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class ConfigModule {
    @Binds
    abstract fun bindApiKeyProvider(impl: AppApiKeyProvider): ApiKeyProvider
}
