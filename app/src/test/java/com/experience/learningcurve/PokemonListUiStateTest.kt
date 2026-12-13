package com.experience.learningcurve

import com.experience.learningcurve.domain.model.PokemonListItem
import com.experience.learningcurve.domain.model.PokemonListPage
import com.experience.learningcurve.domain.model.PokemonListUiState
import org.junit.Test
import org.junit.Assert.*

/**
 * Unit tests for PokemonListUiState when mapping from repository results.
 */
class PokemonListUiStateTest {

    @Test
    fun `Success state contains items`() {
        // Given
        val items = listOf(
            PokemonListItem(id = 1, name = "Bulbasaur", spriteUrl = "https://example.com", types = emptyList()),
            PokemonListItem(id = 2, name = "Ivysaur", spriteUrl = "https://example.com", types = emptyList())
        )
        val hasNext = true

        // When
        val state = PokemonListUiState.Success(items, hasNext, false)

        // Then
        assertTrue(state is PokemonListUiState.Success)
        val successState = state as PokemonListUiState.Success
        assertEquals(2, successState.items.size)
        assertTrue(successState.hasNext)
        assertFalse(successState.isLoadingMore)
    }

    @Test
    fun `Success state with empty items`() {
        // Given
        val items = emptyList<PokemonListItem>()
        val hasNext = false

        // When
        val state = PokemonListUiState.Success(items, hasNext, false)

        // Then
        val successState = state as PokemonListUiState.Success
        assertTrue(successState.items.isEmpty())
        assertFalse(successState.hasNext)
    }

    @Test
    fun `Error state contains message`() {
        // Given
        val message = "Network error"
        val retry = {}

        // When
        val state = PokemonListUiState.Error(message, retry)

        // Then
        assertTrue(state is PokemonListUiState.Error)
        val errorState = state as PokemonListUiState.Error
        assertEquals(message, errorState.message)
    }

    @Test
    fun `Loading state is correct`() {
        // When
        val state = PokemonListUiState.Loading

        // Then
        assertTrue(state is PokemonListUiState.Loading)
    }
}