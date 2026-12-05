package com.experience.learningcurve.domain.usecase

import com.experience.learningcurve.domain.model.Pokemon
import com.experience.learningcurve.domain.repository.PokemonRepository
import kotlin.Result

class GetPokemonUseCase(private val repository: PokemonRepository) {
    suspend operator fun invoke(id: Int): Result<Pokemon> = repository.getPokemon(id)
}