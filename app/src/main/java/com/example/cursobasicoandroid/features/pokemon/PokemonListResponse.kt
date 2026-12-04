package com.example.cursobasicoandroid.features.pokemon

import kotlinx.serialization.Serializable

@Serializable
data class PokemonListResponse(
    val count: Int,
    val next: String? = null,
    val previous: String? = null,
    val results: List<PokemonSummary>
)

@Serializable
data class PokemonSummary(
    val name: String,
    val url: String
)
