package com.experience.learningcurve.ui.pokemon.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.experience.learningcurve.domain.usecase.GetPokemonUseCase
import com.experience.learningcurve.ui.pokemon.detail.PokemonDetailUiState.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PokemonDetailViewModel(
    private val getPokemonUseCase: GetPokemonUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<PokemonDetailUiState>(Loading)
    val uiState = _uiState.asStateFlow()

    fun loadPokemon(id: Int) {
        viewModelScope.launch {
            _uiState.value = Loading
            val result = getPokemonUseCase(id)
            _uiState.value = result.fold(
                onSuccess = { pokemon -> Success(pokemon) },
                onFailure = { exception -> Error(exception.message ?: "Unknown error", { loadPokemon(id) }) }
            )
        }
    }
}