package com.auralis.core.config

interface ApiKeyProvider {
    fun getGeminiApiKey(): String
}
