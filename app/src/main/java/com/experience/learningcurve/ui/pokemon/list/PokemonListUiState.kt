package com.experience.learningcurve.ui.pokemon.list

import com.experience.learningcurve.domain.model.PokemonListItem

sealed interface PokemonListUiState {
    data class Success(
        val items: List<PokemonListItem>,
        val hasNext: Boolean,
        val isLoadingMore: Boolean = false
    ) : PokemonListUiState

    data class Error(val message: String, val retry: () -> Unit) : PokemonListUiState
    object Loading : PokemonListUiState
}
