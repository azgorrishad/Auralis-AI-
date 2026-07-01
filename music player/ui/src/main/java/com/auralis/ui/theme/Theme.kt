package com.auralis.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
fun AuralisTheme(content: @Composable () -> Unit) {
    MaterialTheme {
        content()
    }
}
