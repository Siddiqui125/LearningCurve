package com.experience.learningcurve.data.api.pokemon

import com.google.gson.annotations.SerializedName

data class PokemonDetailResponse(
    val id: Int,
    val name: String,
    @SerializedName("base_experience") val baseExperience: Int,
    val height: Int,
    val weight: Int,
    val sprites: SpritesResponse,
    val types: List<TypeSlotResponse>,
    val stats: List<StatResponse>,
    val abilities: List<AbilitySlotResponse>,
    val species: NamedApiResourceResponse
)

data class SpritesResponse(
    @SerializedName("front_default") val frontDefault: String?,
    @SerializedName("other") val otherSprites: OtherSpritesResponse?
)

data class OtherSpritesResponse(
    @SerializedName("official-artwork") val officialArtwork: OfficialArtworkResponse?
)

data class OfficialArtworkResponse(
    @SerializedName("front_default") val frontDefault: String?
)

data class TypeSlotResponse(
    val slot: Int,
    val type: NamedApiResourceResponse
)

data class StatResponse(
    @SerializedName("base_stat") val baseStat: Int,
    val stat: NamedApiResourceResponse
)

data class AbilitySlotResponse(
    @SerializedName("is_hidden") val isHidden: Boolean,
    val slot: Int,
    val ability: NamedApiResourceResponse
)

data class NamedApiResourceResponse(
    val name: String,
    val url: String
) {
    fun extractId(): Int = url.split("/").filter { it.isNotBlank() }.last().toInt()
}
