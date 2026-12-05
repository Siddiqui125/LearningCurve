package com.experience.learningcurve.ui.pokemon.list

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Chip
import com.experience.learningcurve.domain.model.PokemonListItem
import coil3.compose.AsyncImage
import java.util.Locale
import androidx.compose.ui.platform.LocalLocale

@Composable
fun PokemonListScreen(
    viewModel: PokemonListViewModel,
    onItemClick: (PokemonListItem) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    when (uiState) {
        is PokemonListUiState.Success -> PokemonListContent(
            items = (uiState as PokemonListUiState.Success).items,
            hasNext = (uiState as PokemonListUiState.Success).hasNext,
            isLoadingMore = (uiState as PokemonListUiState.Success).isLoadingMore,
            onLoadMore = { viewModel.loadMore() },
            onItemClick = onItemClick
        )

        is PokemonListUiState.Error -> {
            ErrorListScreen(
                (uiState as PokemonListUiState.Error).message,
                (uiState as PokemonListUiState.Error).retry
            )
        }

        is PokemonListUiState.Loading -> {
            LoadingListScreen()
        }
    }
}

@Composable
fun ErrorListScreen(message: String, retry: () -> Unit) {
    Column(
        Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Error :$message", fontSize = 18.sp, color = Color.Red)
        Button(onClick = { retry() }, modifier = Modifier.padding(top = 16.dp)) {
            Text(text = "Retry")
        }
    }
}

@Composable
fun LoadingListScreen() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Loading...")
    }
}

@Composable
fun PokemonListContent(
    items: List<PokemonListItem>,
    hasNext: Boolean,
    isLoadingMore: Boolean,
    onLoadMore: () -> Unit,
    onItemClick: (PokemonListItem) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = (androidx.compose.foundation.layout.PaddingValues(16.dp))
    ) {
        items(items) { pokemon ->
            PokemonListItemCard(
                pokemon = pokemon,
                onClick = { onItemClick(pokemon) }
            )
        }
        if (hasNext) {
            item {
                if (isLoadingMore) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(text = "Loading more...", fontSize = 16.sp)
                    }
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    )
                }
            }
        }
    }
}


@SuppressLint("NonObservableLocale")
@Composable
fun PokemonListItemCard(pokemon: PokemonListItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxSize()
            .padding(8.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = pokemon.spriteUrl,
                contentDescription = pokemon.name,
                modifier = Modifier.height(50.dp)
            )
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = "${pokemon.name} # ${pokemon.id}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                pokemon.types.forEach { type ->
                    AssistChip(
                        onClick = { /* Handle click */ },
                        label = {
                            Text(
                                text = type.apiName.replaceFirstChar {
                                    if (it.isLowerCase()) it.titlecase(LocalLocale.current.platformLocale) else it.toString()
                                },
                                color = Color.White
                            )
                        },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = Color(type.color)
                        ),
                        border = null // Optional: removes the default outline border on colored chips
                    )
                }
            }
        }
    }
}