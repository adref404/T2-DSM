package com.dsm.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.dsm.artspace.ui.theme.ArtSpaceTheme
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dsm.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtSpaceTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ArtSpaceApp()
                }
            }
        }
    }
}

@Composable
fun ArtSpaceApp() {
    // Estado para controlar qué obra de arte se muestra
    var currentArtwork by remember { mutableStateOf(1) }

    // Contenedor principal con Column
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Sección A: Muro con la obra de arte
        ArtworkWall(artworkId = currentArtwork)

        Spacer(modifier = Modifier.height(16.dp))

        // Sección B: Descriptor de la obra
        ArtworkDescriptor(artworkId = currentArtwork)

        Spacer(modifier = Modifier.height(16.dp))

        // Sección C: Controlador de pantalla (botones)
        DisplayController(
            onPreviousClick = {
                currentArtwork = when (currentArtwork) {
                    1 -> 4  // Si está en la primera, va a la última
                    else -> currentArtwork - 1
                }
            },
            onNextClick = {
                currentArtwork = when (currentArtwork) {
                    4 -> 1  // Si está en la última, va a la primera
                    else -> currentArtwork + 1
                }
            }
        )
    }
}

@Composable
fun ArtworkWall(artworkId: Int) {
    // Surface para el marco de la obra
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(32.dp),
        shadowElevation = 8.dp,
        color = MaterialTheme.colorScheme.surface
    ) {
        // Imagen de la obra de arte
        val imageResource = when (artworkId) {
            1 -> R.drawable.artwork1
            2 -> R.drawable.artwork2
            3 -> R.drawable.artwork3
            4 -> R.drawable.artwork4
            else -> R.drawable.artwork1
        }

        Image(
            painter = painterResource(id = imageResource),
            contentDescription = getArtworkTitle(artworkId),
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            contentScale = ContentScale.FillWidth
        )
    }
}

@Composable
fun ArtworkDescriptor(artworkId: Int) {
    // Surface para el descriptor
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Título de la obra
            Text(
                text = getArtworkTitle(artworkId),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Artista y año
            Row {
                Text(
                    text = getArtworkArtist(artworkId),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = " (${getArtworkYear(artworkId)})"
                )
            }
        }
    }
}

@Composable
fun DisplayController(
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Botón Previous
        Button(
            onClick = onPreviousClick,
            modifier = Modifier.weight(1f)
        ) {
            Text(text = "Previous")
        }

        Spacer(modifier = Modifier.width(16.dp))

        // Botón Next
        Button(
            onClick = onNextClick,
            modifier = Modifier.weight(1f)
        ) {
            Text(text = "Next")
        }
    }
}

// Funciones helper para obtener información de las obras
fun getArtworkTitle(id: Int): String {
    return when (id) {
        1 -> "Muelle en el lago"
        2 -> "Lago con montañas"
        3 -> "Catarata"
        4 -> "Bosque hermoso"
        else -> "Obra Desconocida"
    }
}

fun getArtworkArtist(id: Int): String {
    return when (id) {
        1 -> "Kat Kuan"
        2 -> "María González"
        3 -> "Carlos Pérez"
        4 -> "Ana Silva"
        else -> "Artista Desconocido"
    }
}

fun getArtworkYear(id: Int): Int {
    return when (id) {
        1 -> 2017
        2 -> 2020
        3 -> 2019
        4 -> 2021
        else -> 2000
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpacePreview() {
    ArtSpaceTheme {
        ArtSpaceApp()
    }
}