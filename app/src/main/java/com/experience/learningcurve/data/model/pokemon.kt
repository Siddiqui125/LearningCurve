package com.experience.learningcurve.data.model

import com.google.gson.annotations.SerializedName

data class PokemonApiResponse(
    val id: Int,
    val name: String,
    val sprites: SpritesApi,
    val type: List<TypeSlotApi>,
    @SerializedName("base_experience") val baseExperience: Int
)