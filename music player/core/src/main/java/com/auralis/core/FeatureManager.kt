package com.auralis.core

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FeatureManager @Inject constructor() {
    val enableExperimentalAi: Boolean = false
    val enablePredictiveUi: Boolean = false
    val enableSmartCache: Boolean = true
    val enableVectorEngine: Boolean = false
    val enableDeveloperDashboard: Boolean = true // Toggled via UI in real app
}
