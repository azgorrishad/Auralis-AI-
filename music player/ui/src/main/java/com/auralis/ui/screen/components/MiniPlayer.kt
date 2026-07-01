package com.auralis.ui.screen.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.auralis.ui.viewmodel.PlayerViewModel

@Composable
fun MiniPlayer(playerViewModel: PlayerViewModel = hiltViewModel()) {
    val isPlaying by playerViewModel.isPlaying.collectAsState()

    Surface(color = MaterialTheme.colorScheme.surfaceVariant, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Now Playing...")
            Button(onClick = {
                if (isPlaying) playerViewModel.pause() else playerViewModel.resume()
            }) {
                Text(if (isPlaying) "Pause" else "Play")
            }
        }
    }
}
