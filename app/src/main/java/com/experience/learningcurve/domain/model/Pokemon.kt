package com.experience.learningcurve.domain.model

import androidx.compose.ui.text.font.FontWeight

data class Pokemon(
    val id: Int,
    val name: String,
    val displayName: String,
    val artworkUrl: String,
    val types: List<PokemonType>,
    val stats: List<PokemonStat>,  // Was: List<PokemonType>
    val height: Float,
    val weight: Float,
    val baseExperience: Int,
    val abilities: List<PokemonAbility>,
    val flavorText: String
)

enum class PokemonType(val apiName: String, val color: Int, val icon: String) {
    NORMAL("normal", 0xA8A878, "🟦"),
    FIRE("fire", 0xF08030, "🔥"),
    WATER("water", 0x6890F0, "💧"),
    ELECTRIC("electric", 0xF8D030, "⚡"),
    GRASS("grass", 0x78C850, "🌿"),
    ICE("ice", 0x98D8D8, "❄️"),
    FIGHTING("fighting", 0xC03028, "👊"),
    POISON("poison", 0xA040A0, "☠️"),
    GROUND("ground", 0xE0C068, "🌍"),
    FLYING("flying", 0xA890F0, "🕊️"),
    PSYCHIC("psychic", 0xF85888, "🔮"),
    BUG("bug", 0xA8B820, "🐛"),
    ROCK("rock", 0xB8A038, "🪨"),
    GHOST("ghost", 0x705898, "👻"),
    DRAGON("dragon", 0x7038F8, "🐉"),
    DARK("dark", 0x705848, "🌑"),
    STEEL("steel", 0xB8B8D0, "⚙️"),
    FAIRY("fairy", 0xEE99AC, "🧚"),
    UNKNOWN("unknown", 0x68A090, "❓");

    companion object {
        fun fromApi(apiName: String): PokemonType = entries.firstOrNull { it.apiName == apiName }
            ?: UNKNOWN
    }
}

data class PokemonStat(
    val name: StatName,
    val baseValue: Int
)

enum class StatName(val displayName: String, val apiName: String) {
    HP("HP", "hp"),
    ATTACK("Attack", "attack"),
    DEFENSE("Defense", "defense"),
    SPECIAL_ATTACK("Sp. Atk", "special-attack"),
    SPECIAL_DEFENSE("Sp. Def", "special-defense"),
    SPEED("Speed", "speed");

    companion object {
        fun fromApi(apiName: String): StatName =    entries.firstOrNull { it.apiName == apiName }
            ?: HP
    }
}

data class PokemonAbility(
    val name: String,
    val isHidden: Boolean
)