package com.auralis.ui.screen.player

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.auralis.ui.viewmodel.PlayerViewModel

@Composable
fun NowPlayingScreen(playerViewModel: PlayerViewModel = hiltViewModel()) {
    val isPlaying by playerViewModel.isPlaying.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Now Playing", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(32.dp))
        Row {
            Button(onClick = { playerViewModel.previous() }) { Text("Prev") }
            Spacer(modifier = Modifier.width(16.dp))
            Button(onClick = {
                if (isPlaying) playerViewModel.pause() else playerViewModel.resume()
            }) {
                Text(if (isPlaying) "Pause" else "Play")
            }
            Spacer(modifier = Modifier.width(16.dp))
            Button(onClick = { playerViewModel.next() }) { Text("Next") }
        }
    }
}
