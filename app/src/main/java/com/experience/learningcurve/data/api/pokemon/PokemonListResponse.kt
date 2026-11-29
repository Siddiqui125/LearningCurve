package com.experience.learningcurve.data.api.pokemon

data class PokemonListResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val result: List<NamedApiResourceResponse>
)