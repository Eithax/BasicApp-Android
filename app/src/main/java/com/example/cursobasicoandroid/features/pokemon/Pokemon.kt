package com.example.cursobasicoandroid.features.pokemon

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Pokemon(
    val id: Int,
    val name: String,
    @SerialName("base_experience") val baseExperience: Int,
    val height: Int,
    @SerialName("is_default") val isDefault: Boolean,
    val order: Int,
    val weight: Int,
    val sprites: PokemonSprites,
    val types: List<PokemonTypeSlot> = emptyList(),
    val abilities: List<PokemonAbilitySlot> = emptyList(),
    val stats: List<PokemonStatSlot> = emptyList()
)

@Serializable
data class PokemonSprites(
    @SerialName("front_default") val frontDefault: String? = "https://static.wikia.nocookie.net/pokemon/images/8/87/Pok%C3%A9_Ball.png/revision/latest?cb=20240922024755",
    @SerialName("back_default") val backDefault: String? = "https://static.wikia.nocookie.net/pokemon/images/8/87/Pok%C3%A9_Ball.png/revision/latest?cb=20240922024755",
    @SerialName("front_shiny") val frontShiny: String? = "https://static.wikia.nocookie.net/pokemon/images/8/87/Pok%C3%A9_Ball.png/revision/latest?cb=20240922024755",
    @SerialName("back_shiny") val backShiny: String? = "https://static.wikia.nocookie.net/pokemon/images/8/87/Pok%C3%A9_Ball.png/revision/latest?cb=20240922024755"
)

@Serializable
data class PokemonTypeSlot(
    val slot: Int,
    val type: NamedApiResource
)

@Serializable
data class PokemonTypeInfo(
    val name: String,
    val url: String
)

@Serializable
data class PokemonAbilitySlot(
    @SerialName("is_hidden") val isHidden: Boolean,
    val slot: Int,
    val ability: NamedApiResource
)

@Serializable
data class PokemonAbilityInfo(
    val name: String,
    val url: String
)

@Serializable
data class PokemonStatSlot(
    @SerialName("base_stat") val baseStat: Int,
    val effort: Int = 0,
    val stat: NamedApiResource
)

@Serializable
data class PokemonStatInfo(
    val name: String,
    val url: String
)

@Serializable
data class NamedApiResource(
    val name: String,
    val url: String,
)