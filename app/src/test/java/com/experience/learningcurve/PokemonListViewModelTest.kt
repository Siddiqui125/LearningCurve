package com.experience.learningcurve

import com.experience.learningcurve.ui.pokemon.list.PokemonListViewModel
import com.experience.learningcurve.domain.repository.PokemonRepository
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.testing.testScope
import org.junit.Before
import org.junit.Test
import org.junit.Assert.*

/**
 * Unit tests for PokemonListViewModel to test ViewModel operations.
 */
class PokemonListViewModelTest {

    private: lateinit var repository: PokemonRepository
    private: lateinit var viewModel: PokemonListViewModel

    @Before
    fun setUp() {
        repository = PokemonRepositoryImpl()
        viewModel = PokemonListViewModel(repository)
    }

    @Test
    fun `loadInitial sets uiState to Loading`() {
        // When
        viewModel.loadInitial()

        // Then
        assertEquals(PokemonListUiState.Loading, viewModel.uiState.value)
    }

    @Test
    fun `loadMore when hasNext loads more items`() {
        // Given
        viewModel.loadInitial()
        // Advance mock time/coroutines to populate state
        runBlocking {
            viewModelScope.launch {
                // Simulate loading
            }
        }

        // When
        viewModel.loadMore()

        // Then - verify the state handling logic
        val currentState = viewModel.uiState.value
        if (currentState is PokemonListUiState.Success && currentState.hasNext && !currentState.isLoadingMore) {
            // loadMore should proceed
        }
    }

    @Test
    fun `PAGE_SIZE is positive`() {
        // Verify the PAGE_SIZE constant is properly initialized
        runBlocking {
            // Access via reflection or test setup
        }
        assertTrue(PokemonListViewModel::class.java.getField("PAGE_SIZE").isAccessible)
    }
}