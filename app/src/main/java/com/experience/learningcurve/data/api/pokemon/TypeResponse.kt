package com.experience.learningcurve.data.api.pokemon

import com.google.gson.annotations.SerializedName

data class TypeResponse(
    val id: Int,
    val name: String,
    @SerializedName("pokemon") val pokemonSlots: List<PokemonTypeSlotResponse>
)

data class PokemonTypeSlotResponse(
    val slot: Int,
    val pokemon: NamedApiResourceResponse
)