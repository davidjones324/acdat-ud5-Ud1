package com.pruebas.evaluable_imagenes

import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import androidx.navigation.NavController

@Composable
fun VideoPracticeScreen() {
    val context = LocalContext.current

    val videoUrl =
        "https://rr5---sn-aj4g55-5w.googlevideo.com/videoplayback?expire=1769029698&ei=4utwaYbTA9vPsfIPiba6WA&ip=31.58.151.10&id=o-AG8t-LkNfxoZqwsB0cwEJTDLJOg7SAo1QA9qPLCsdcbG&itag=18&source=youtube&requiressl=yes&xpc=EgVo2aDSNQ%3D%3D&rms=au%2Cau&bui=AW-iu_ojM4Hud0MIkUsFCtqJQAVGHPsGqQPFb361Vs5OiFEc-pYOoblS1kTxtHt_WyhMSna6QEG9QPA9&spc=q5xjPB5X6wdy00ZXnARWIN9Dy7ull4t2qc7fLvOlzJw-PQd8D_w47CAcfOGbVbxg8d0&vprv=1&svpuc=1&mime=video%2Fmp4&rqh=1&cnr=14&ratebypass=yes&dur=57.608&lmt=1749943124886737&fexp=51552689,51565116,51565682,51580968,51626155&c=ANDROID&txp=5430534&sparams=expire%2Cei%2Cip%2Cid%2Citag%2Csource%2Crequiressl%2Cxpc%2Cbui%2Cspc%2Cvprv%2Csvpuc%2Cmime%2Crqh%2Ccnr%2Cratebypass%2Cdur%2Clmt&sig=AJEij0EwRQIhAIv1SYDrUeLUhmUrAF0o_rSbAYAwqt5TeudJMstnLiaTAiBfvGlh2aPumnwTTreiLfAk4IaVxUoMjB6vrSCBrFSprA%3D%3D&rm=sn-a5mele7z&rrc=104,191&req_id=181ee0fcf2d6a3ee&cps=0&ipbypass=yes&redirect_counter=2&cm2rm=sn-h5qzd7e&cms_redirect=yes&cmsv=e&met=1769008105,&mh=OH&mip=185.251.210.8&mm=34&mn=sn-aj4g55-5w&ms=ltu&mt=1769007874&mv=m&mvi=5&pl=22&lsparams=cps,ipbypass,met,mh,mip,mm,mn,ms,mv,mvi,pl,rms&lsig=APaTxxMwRQIhAKymRORSgMW1c5_ZcB5TkHvbYkt64Mr1QGNyq-2xPSjRAiA8G5txKijcsLEdBJvej0t09RGOkfC64QUREN70UWV_vA%3D%3D"

    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            setMediaItem(MediaItem.fromUri(videoUrl))
            prepare()
            playWhenReady = true
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            exoPlayer.release()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Práctica 3 Vídeo",
            style = MaterialTheme.typography.titleLarge
        )

        AndroidView(
            factory = { ctx ->
                PlayerView(ctx).apply {
                    player = exoPlayer
                    useController = true
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
        )
    }
}
