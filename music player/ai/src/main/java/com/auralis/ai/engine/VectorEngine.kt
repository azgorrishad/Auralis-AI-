package com.auralis.ai.engine

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class VectorEngine @Inject constructor() {
    fun calculateCosineSimilarity(vecA: FloatArray, vecB: FloatArray): Float {
        // Simple dot product computation
        var dotProduct = 0f
        var normA = 0f
        var normB = 0f
        for (i in vecA.indices) {
            dotProduct += vecA[i] * vecB[i]
            normA += vecA[i] * vecA[i]
            normB += vecB[i] * vecB[i]
        }
        return if (normA == 0f || normB == 0f) 0f else (dotProduct / (Math.sqrt(normA.toDouble()) * Math.sqrt(normB.toDouble()))).toFloat()
    }
}
