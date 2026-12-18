package com.sherov.pz12.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sherov.pz12.data.MovieRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(movieId: Int, onBack: () -> Unit) {
    val movie = MovieRepository.getById(movieId) ?: return
    val favorite = MovieRepository.isFavorite(movieId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(movie.title) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text(movie.title, style = MaterialTheme.typography.headlineMedium)
            Text(
                "${movie.year} • ${movie.genre} • ★ ${movie.rating}",
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(Modifier.height(16.dp))
            Text(movie.description, style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(24.dp))
            if (favorite) {
                OutlinedButton(onClick = { MovieRepository.toggleFavorite(movieId) }) {
                    Text("Убрать из избранного")
                }
            } else {
                Button(onClick = { MovieRepository.toggleFavorite(movieId) }) {
                    Text("❤ В избранное")
                }
            }
        }
    }
}
