package com.experience.learningcurve.ui.pokemon.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.experience.learningcurve.domain.model.Pokemon

@Composable
fun PokemonDetailScreen(viewModel: PokemonDetailViewModel, pokemonId: Int) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    when (uiState) {
        is PokemonDetailUiState.Loading -> LoadingScreen()
        is PokemonDetailUiState.Success -> PokemonDetailContent((uiState as PokemonDetailUiState.Success).pokemon)
        is PokemonDetailUiState.Error -> ErrorScreen(
            (uiState as PokemonDetailUiState.Error).message,
            (uiState as PokemonDetailUiState.Error).retry
        )
    }

}


@Composable
fun LoadingScreen() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Loading..", fontSize = 24.sp)
    }
}

@Composable
fun ErrorScreen(message: String, retry: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Error: $message", fontSize = 18.sp, color = Color.Red)
        Button(onClick = retry, modifier = Modifier.padding(top = 16.dp)) {
            Text(text = "Retry", fontSize = 18.sp)
        }
    }
}

@Composable
fun PokemonDetailContent(pokemon: Pokemon) {
    TODO("Not yet implemented")
}