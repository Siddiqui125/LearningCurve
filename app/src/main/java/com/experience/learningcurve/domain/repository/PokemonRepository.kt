package com.experience.learningcurve.domain.repository

import com.experience.learningcurve.domain.model.Pokemon
import com.experience.learningcurve.domain.model.PokemonListItem
import com.experience.learningcurve.domain.model.PokemonListPage
import com.experience.learningcurve.domain.model.PokemonType

interface PokemonRepository {
    suspend fun getPokemon(id: Int): Result<Pokemon>
    suspend fun getPokemonList(limit: Int, offset: Int): Result<PokemonListPage>
    suspend fun searchPokemon(query: String): Result<List<PokemonListItem>>
    suspend fun getPokemonByType(type: PokemonType): Result<List<PokemonListItem>>
}