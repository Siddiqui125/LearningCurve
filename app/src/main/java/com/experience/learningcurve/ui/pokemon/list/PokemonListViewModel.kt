package com.experience.learningcurve.ui.pokemon.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.experience.learningcurve.domain.model.PokemonListItem
import com.experience.learningcurve.domain.model.PokemonListPage
import com.experience.learningcurve.domain.repository.PokemonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PokemonListViewModel(private val repository: PokemonRepository) : ViewModel() {
    private val _uiState = MutableStateFlow<PokemonListUiState>(PokemonListUiState.Loading)
    val uiState = _uiState.asStateFlow()


    private var currentOffset = 0
    private val PAGE_SIZE = 20
    private var allItems = mutableListOf<PokemonListItem>()

    fun loadInitial() {
        viewModelScope.launch {
            _uiState.value = PokemonListUiState.Loading
            loadPage(offset = 0, isInitial = true)
        }
    }

    fun loadMore() {
        val currentState = _uiState.value
        if (currentState is PokemonListUiState.Success && currentState.hasNext
            && !currentState.isLoadingMore
        ) {
            viewModelScope.launch {
                _uiState.value = currentState.copy(isLoadingMore = true)
                loadPage(offset = currentOffset, isInitial = false)
            }
        }
    }

    private suspend fun loadPage(offset: Int, isInitial: Boolean) {
        val result = repository.getPokemonList(PAGE_SIZE, offset)
        result.fold(
            onSuccess = { page: PokemonListPage ->
                if (isInitial) allItems.clear()
                allItems.addAll(page.items)
                currentOffset = offset + PAGE_SIZE

                _uiState.value = PokemonListUiState.Success(
                    items = allItems.toList(),
                    hasNext = page.hasNextPage,
                    isLoadingMore = false
                )
            },
            onFailure = { exception ->
                val state = _uiState.value
                _uiState.value = when (state) {
                    is PokemonListUiState.Success -> state.copy(isLoadingMore = false)
                    else -> PokemonListUiState.Error(exception.message ?: "Error Message", {
                        loadInitial()
                    })
                }
            }
        )
    }
}
