package com.experience.learningcurve.data.mapper

import com.experience.learningcurve.data.api.pokemon.AbilitySlotResponse
import com.experience.learningcurve.data.api.pokemon.PokemonDetailResponse
import com.experience.learningcurve.data.api.pokemon.PokemonSpeciesResponse
import com.experience.learningcurve.data.api.pokemon.SpritesResponse
import com.experience.learningcurve.data.api.pokemon.StatResponse
import com.experience.learningcurve.domain.model.Pokemon
import com.experience.learningcurve.domain.model.PokemonAbility
import com.experience.learningcurve.domain.model.PokemonListItem
import com.experience.learningcurve.domain.model.PokemonStat
import com.experience.learningcurve.domain.model.PokemonType
import com.experience.learningcurve.domain.model.StatName
import java.util.Locale

object PokemonMapper {
    fun toDomain(detail: PokemonDetailResponse, species: PokemonSpeciesResponse): Pokemon {
        return Pokemon(
            id = detail.id,
            name = detail.name,
            displayName = detail.name.capitalize(),
            artworkUrl = resolveArtworkUrl(detail.sprites),  // FIXED: detail.sprites
            types = detail.types.map { TypeMapper.toDomain(it.type.name) },  // FIXED: plural + types
            stats = detail.stats.map(StatMapper::toDomain),  // FIXED: plural
            height = detail.height / 10f,
            weight = detail.weight / 10f,
            baseExperience = detail.baseExperience,
            abilities = detail.abilities.map(AbilityMapper::toDomain),
            flavorText = extractEnglishFlavorText(species),
        )
    }

    fun toListItem(detail: PokemonDetailResponse): PokemonListItem = PokemonListItem(
        id = detail.id,
        name = detail.name.capitalize(),
        spriteUrl = detail.sprites.frontDefault ?: "",  // FIXED: singular spriteUrl
        types = detail.types.map { TypeMapper.toDomain(it.type.name) }  // FIXED: plural types
    )

    private fun resolveArtworkUrl(sprites: SpritesResponse): String =
        sprites.otherSprites?.officialArtwork?.frontDefault
            ?: sprites.frontDefault
            ?: ""

    private fun extractEnglishFlavorText(species: PokemonSpeciesResponse): String =
        species.flavorTextEntries
            .firstOrNull { it.language.name == "en" }
            ?.flavorText
            ?.replace("\n", " ")
            ?.replace("\u000C", " ")
            ?.trim()
            ?: ""
}

object TypeMapper {
    fun toDomain(apiName: String): PokemonType = PokemonType.fromApi(apiName)
}

object StatMapper {
    fun toDomain(response: StatResponse): PokemonStat = PokemonStat(
        name = StatName.fromApi(response.stat.name),
        baseValue = response.baseStat
    )
}

object AbilityMapper {
    fun toDomain(response: AbilitySlotResponse): PokemonAbility = PokemonAbility(
        name = response.ability.name.replace("-", " ").capitalize(Locale.ROOT),
        isHidden = response.isHidden
    )
}