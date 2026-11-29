package com.experience.learningcurve.data.api.pokemon

import com.google.gson.annotations.SerializedName

data class PokemonSpeciesResponse(
    val flavorTextEntries: List<FlavorTextEntryResponse>
)

data class FlavorTextEntryResponse(
    @SerializedName("flavor_text") val flavorText: String,
    val language: NamedApiResourceResponse,
    val version: NamedApiResourceResponse
)