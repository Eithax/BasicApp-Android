package com.example.cursobasicoandroid.features.pokemon

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PokemonSpeciesResponse(
    @SerialName("gender_rate") val genderRate: Int? = null,
    @SerialName("capture_rate") val captureRate: Int? = null,
    @SerialName("base_happiness") val baseFriendship: Int? = null,
    @SerialName("hatch_counter") val eggCycles: Int? = null,
    @SerialName("growth_rate") val growthRate: NamedApiResource,
    @SerialName("egg_groups") val eggsGroups: List<NamedApiResource>,
    val genera: List<GenusEntry>
)

@Serializable
data class GenusEntry(
    val genus: String,
    val language: NamedApiResource
)