package com.experience.learningcurve.data.api.pokemon

import com.google.gson.annotations.SerializedName

data class PokemonListResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    @SerializedName("results") val results: List<NamedApiResourceResponse>
)