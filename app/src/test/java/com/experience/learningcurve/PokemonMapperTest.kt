package com.experience.learningcurve

import com.experience.learningcurve.data.api.pokemon.PokemonDetailResponse
import com.experience.learningcurve.data.api.pokemon.PokemonSpeciesResponse
import com.experience.learningcurve.data.api.pokemon.SpritesResponse
import com.experience.learningcurve.data.api.pokemon.OtherSpritesResponse
import com.experience.learningcurve.data.api.pokemon.OfficialArtworkResponse
import com.experience.learningcurve.data.api.pokemon.TypeSlotResponse
import com.experience.learningcurve.data.api.pokemon.StatResponse
import com.experience.learningcurve.data.api.pokemon.AbilitySlotResponse
import com.experience.learningcurve.data.api.pokemon.NamedApiResourceResponse
import com.experience.learningcurve.domain.model.Pokemon
import com.experience.learningcurve.domain.model.PokemonType
import com.experience.learningcurve.domain.model.PokemonStat
import com.experience.learningcurve.domain.model.StatName
import com.experience.learningcurve.data.mapper.PokemonMapper
import org.junit.Test
import org.junit.Assert.*

/**
 * Unit tests for PokemonMapper to ensure proper mapping from API responses to domain models.
 */
class PokemonMapperTest {

    private val detailResponse = PokemonDetailResponse(
        id = 1,
        name = "bulbasaur",
        baseExperience = 64,
        height = 7,
        weight = 69,
        sprites = SpritesResponse(
            frontDefault = "https://example.com/bulbasaur.png",
            otherSprites = OtherSpritesResponse(
                officialArtwork = OfficialArtworkResponse(frontDefault = "https://example.com/official-art.png")
            )
        ),
        types = listOf(TypeSlotResponse(slot = 1, type = NamedApiResourceResponse(name = "grass", url = "https://pokeapi.co/api/v2/type/12/"))),
        stats = listOf(
            StatResponse(baseStat = 45, stat = NamedApiResourceResponse(name = "hp", url = "https://pokeapi.co/api/v2/stat/1/")),
            StatResponse(baseStat = 49, stat = NamedApiResourceResponse(name = "attack", url = "https://pokeapi.co/api/v2/stat/2/"))
        ),
        abilities = listOf(AbilitySlotResponse(isHidden = false, slot = 1, ability = NamedApiResourceResponse(name = "overgrow", url = "https://pokeapi.co/api/v2/ability/1/")),
            AbilitySlotResponse(isHidden = true, slot = 3, ability = NamedApiResourceResponse(name = "chlorophyll", url = "https://pokeapi.co/api/v2/ability/2/")))
    )

    private val speciesResponse = PokemonSpeciesResponse(
        flavorTextEntries = listOf(
            FlavorTextEntryResponse(
                flavorText = "A seed was planted on its back at birth. The seed grows while this Pokémon\npulls nutrients from the seed.",
                language = NamedApiResourceResponse(name = "en", url = ""),
                version = NamedApiResourceResponse(name = "red", url = "")
            )
        )
    )

    @Test
    fun `toDomain maps detail and species correctly`() {
        // When
        val pokemon = PokemonMapper.toDomain(detailResponse, speciesResponse)

        // Then
        assertEquals(1, pokemon.id)
        assertEquals("Bulbasaur", pokemon.displayName)
        assertEquals("https://example.com/bulbasaur.png", pokemon.artworkUrl)
        assertEquals(listOf(PokemonType("grass", 0xA8A878, "🟦")), pokemon.types)
        assertEquals(3, pokemon.stats.size)
        assertEquals("HP", pokemon.stats[0].name.displayName)
        assertEquals(45, pokemon.stats[0].baseValue)
        assertEquals(64, pokemon.baseExperience)
        assertEquals("A seed was planted on its back at birth. The seed grows while this Pokémon\npulls nutrients from the seed.", pokemon.flavorText)
    }

    @Test
    fun `toListItem maps detail correctly`() {
        // When
        val listItem = PokemonMapper.toListItem(detailResponse)

        // Then
        assertEquals(1, listItem.id)
        assertEquals("Bulbasaur", listItem.name)
        assertEquals("https://example.com/bulbasaur.png", listItem.spriteUrl)
        assertEquals(2, listItem.types.size)
    }
}