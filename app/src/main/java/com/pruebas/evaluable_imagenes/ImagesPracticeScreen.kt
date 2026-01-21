package com.pruebas.evaluable_imagenes


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter

@Composable
fun ImagesPracticeScreen() {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Práctica 1 Imágenes",
            style = MaterialTheme.typography.titleLarge
        )

        Text(text = "Imagen local", style = MaterialTheme.typography.titleMedium)

        Image(
            painter = painterResource(id = R.drawable.agumon),
            contentDescription = "Imagen local del proyecto",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            contentScale = ContentScale.Crop
        )

        Text(text = "Imagen remota", style = MaterialTheme.typography.titleMedium)

        AsyncImage(
            model = ImageRequest.Builder(context)
                .data("https://picsum.photos/800/400")
                .crossfade(true)
                .build(),
            placeholder = painterResource(R.drawable.metalgreimon),
            contentDescription = "Imagen descargada desde Internet",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            contentScale = ContentScale.Crop
        )
    }
}
@Composable
fun ImagesPracticeScreen(navController: NavController) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        // Imagen local
        Image(
            painter = painterResource(id = R.drawable.agumon),
            contentDescription = "Agumon",
            modifier = Modifier.size(200.dp)
        )

        // Imagen remota
        Image(
            painter = painterResource(id = R.drawable.metalgreimon),
            contentDescription = "Agumon",
            modifier = Modifier.size(200.dp)
        )

        Button(onClick = { navController.navigate("audio") }) {
            Text("Ir a audio")
        }
    }
}
