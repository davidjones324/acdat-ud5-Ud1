package com.pruebas.evaluable_imagenes

import android.media.MediaPlayer
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun AudioPracticeScreen(navController: NavController) {
    val context = LocalContext.current

    val player = remember {
        MediaPlayer.create(context, R.raw.audio)
    }

    DisposableEffect(Unit) {
        onDispose {
            try {
                if (player.isPlaying) player.stop()
            } catch (_: IllegalStateException) {}
            player.release()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Práctica 2 Audio",
            style = MaterialTheme.typography.titleLarge
        )

        // 🔥🔥🔥 AQUÍ VAN LOS 3 BOTONES 🔥🔥🔥
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {

            // PLAY
            Button(onClick = {
                if (!player.isPlaying) {
                    player.start()
                }
            }) {
                Text("Play")
            }

            // PAUSE
            Button(onClick = {
                if (player.isPlaying) {
                    player.pause()
                }
            }) {
                Text("Pause")
            }

            // REINICIAR
            Button(onClick = {
                player.seekTo(0)
                if (player.isPlaying) {
                    player.pause()
                }
            }) {
                Text("Reiniciar")
            }
        }

        Button(onClick = { navController.navigate("video") }) {
            Text("Ir a Vídeo")
        }
    }
}


