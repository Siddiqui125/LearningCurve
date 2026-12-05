package com.experience.learningcurve.data.repository

import com.experience.learningcurve.data.api.ApiClient
import com.experience.learningcurve.data.mapper.PokemonMapper
import com.experience.learningcurve.data.mapper.TypeMapper
import com.experience.learningcurve.domain.model.Pokemon
import com.experience.learningcurve.domain.model.PokemonListItem
import com.experience.learningcurve.domain.model.PokemonListPage
import com.experience.learningcurve.domain.model.PokemonType
import com.experience.learningcurve.domain.repository.PokemonRepository
import retrofit2.HttpException

class PokemonRepositoryImpl : PokemonRepository {

    private val api = ApiClient.pokeApiService
    private val mapper = PokemonMapper

    override suspend fun getPokemon(id: Int): Result<Pokemon> {
        return try {
            // Parallel calls: detail + species
            val detailResponse = api.getPokemon(id.toString())
            val speciesResponse = api.getPokemonSpecies(id)

            // Map to domain
            val pokemon = mapper.toDomain(detailResponse, speciesResponse)
            Result.success(pokemon)
        } catch (e: HttpException) {
            Result.failure(mapHttpException(e))
        } catch (e: Exception) {
            Result.failure(Exception("Network error: ${e.message}"))
        }
    }

    override suspend fun getPokemonList(limit: Int, offset: Int): Result<PokemonListPage> {
        return try {
            val response = api.getPokemonList(limit, offset)

            // Map list items (need detail call for sprite/types - simplified here)
            val items = response.results.map { resource ->
                PokemonListItem(
                    id = resource.extractId(),
                    name = resource.name.capitalize(),
                    spriteUrl = "",  // Would need detail call per item - see note below
                    types = emptyList()
                )
            }

            Result.success(
                PokemonListPage(
                    items = items,
                    hasNextPage = response.next != null,
                    nextOffset = if (response.next != null) offset + limit else null
                )
            )
        } catch (e: HttpException) {
            Result.failure(mapHttpException(e))
        } catch (e: Exception) {
            Result.failure(Exception("Network error: ${e.message}"))
        }
    }

    override suspend fun searchPokemon(query: String): Result<List<PokemonListItem>> {
        // PokeAPI doesn't have search endpoint - client-side filter
        // Option 1: Fetch all (not practical)
        // Option 2: Try exact match via getPokemon(name)
        return try {
            val response = api.getPokemon(query.lowercase())
            val item = PokemonListItem(
                id = response.id,
                name = response.name.capitalize(),
                spriteUrl = response.sprites.frontDefault ?: "",
                types = response.types.map { TypeMapper.toDomain(it.type.name) })
            Result.success(listOf(item))
        } catch (e: HttpException) {
            if (e.code() == 404) Result.success(emptyList()) else Result.failure(mapHttpException(e))
        } catch (e: Exception) {
            Result.failure(Exception("Search error: ${e.message}"))
        }
    }

    override suspend fun getPokemonByType(type: PokemonType): Result<List<PokemonListItem>> {
        return try {
            val response = api.getPokemonByType(type.apiName)

            // Need detail calls for sprites/types - simplified
            val items = response.pokemonSlots.map { slot ->
                PokemonListItem(
                    id = slot.pokemon.extractId(),
                    name = slot.pokemon.name.capitalize(),
                    spriteUrl = "",
                    types = listOf(type)
                )
            }
            Result.success(items)
        } catch (e: HttpException) {
            Result.failure(mapHttpException(e))
        } catch (e: Exception) {
            Result.failure(Exception("Type filter error: ${e.message}"))
        }
    }

    private fun mapHttpException(e: HttpException): Exception = when (e.code()) {
        404 -> Exception("Not found")
        429 -> Exception("Rate limited - try again later")
        500, 502, 503 -> Exception("Server error")
        else -> Exception("HTTP ${e.code()}: ${e.message()}")
    }
}