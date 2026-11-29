package com.experience.learningcurve.domain.model

data class PokemonListPage(
    val items: List<PokemonListItem>,
    val hasNextPage: Boolean,
    val nextOffset: Int? = null
)