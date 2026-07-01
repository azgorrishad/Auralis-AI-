package com.auralis.app.config

import com.auralis.app.BuildConfig
import com.auralis.core.config.ApiKeyProvider
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppApiKeyProvider @Inject constructor() : ApiKeyProvider {
    override fun getGeminiApiKey(): String {
        return BuildConfig.GEMINI_API_KEY
    }
}
