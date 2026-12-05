package com.experience.learningcurve.data.api

import com.experience.learningcurve.data.api.pokemon.PokemonDetailResponse
import com.experience.learningcurve.data.api.pokemon.PokemonListResponse
import com.experience.learningcurve.data.api.pokemon.PokemonSpeciesResponse
import com.experience.learningcurve.data.api.pokemon.TypeResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokeApiService {
    @GET("pokemon/{id}")
    suspend fun getPokemon(@Path("id") id: String): PokemonDetailResponse

    @GET("pokemon")
    suspend fun getPokemonList(
        @Query("limit") limit: Int = 20,
        @Query("Offset") offset: Int = 0
    ): PokemonListResponse

    @GET("pokemon-species/{id}")
    suspend fun getPokemonSpecies(@Path("id") id: Int): PokemonSpeciesResponse

    @GET("type/{name}")
    suspend fun getPokemonByType(@Path("name") name: String): TypeResponse
}