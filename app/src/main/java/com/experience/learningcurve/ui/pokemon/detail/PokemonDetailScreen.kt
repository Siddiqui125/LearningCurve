package com.experience.learningcurve.ui.pokemon.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.wear.compose.material.ChipDefaults
import coil3.compose.AsyncImage
import com.experience.learningcurve.domain.model.Pokemon
import java.util.Locale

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
        Text(text = "Loading...", fontSize = 24.sp)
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
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
    ) {
        AsyncImage(
            model = pokemon.artworkUrl,
            contentDescription = pokemon.displayName,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Text(
            text = "${pokemon.displayName} #${pokemon.id}",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            pokemon.types.forEach { type ->
                AssistChip(
                    label = { Text(text = type.apiName.capitalize(Locale.ROOT)) },
                    onClick = { /* Handle click */ },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = Color(type.color)
                    )
                )
            }
        }
        Text(text = "Base Stats", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            pokemon.stats.forEach { stat ->
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = stat.name.displayName.capitalize(Locale.ROOT))
                    Text(text = "${stat.baseValue}", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        Text(text = "About", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(text = pokemon.flavorText, fontSize = 16.sp)
    }
}
