package com.auralis.ui.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.auralis.ui.screen.components.MiniPlayer
import com.auralis.ui.screen.library.LibraryScreen
import com.auralis.ui.screen.player.NowPlayingScreen
import com.auralis.ui.screen.settings.SettingsScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = { MiniPlayer() }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "library",
            modifier = Modifier.padding(innerPadding).fillMaxSize()
        ) {
            composable("library") {
                LibraryScreen()
            }
            composable("player") {
                NowPlayingScreen()
            }
            composable("settings") {
                SettingsScreen()
            }
        }
    }
}
