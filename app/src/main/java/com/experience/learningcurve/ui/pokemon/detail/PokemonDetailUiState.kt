package com.experience.learningcurve.ui.pokemon.detail

import com.experience.learningcurve.domain.model.Pokemon

sealed interface PokemonDetailUiState {
    data class Success(val pokemon: Pokemon) : PokemonDetailUiState
    data class Error(val message: String, val retry: () -> Unit) : PokemonDetailUiState
    object Loading : PokemonDetailUiState
}
