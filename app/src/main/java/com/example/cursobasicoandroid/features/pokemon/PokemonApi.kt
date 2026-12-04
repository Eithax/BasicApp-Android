package com.example.cursobasicoandroid.features.pokemon

import com.example.cursobasicoandroid.core.PokemonDetail
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

const val BASE_URL = "https://pokeapi.co/api/v2/"
const val DEFAULT_SPRITE_BASE_URL = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/"
const val GET_POKEMON_LIMIT = 20

interface PokemonApiService {

    @GET("pokemon")
    suspend fun getPokemonList(
        @Query("offset") offset: Int = 0,
        @Query("limit") limit: Int = 20
    ): PokemonListResponse

    @GET("pokemon/{id}")
    suspend fun getPokemonById(
        @Path("id") pokemonId: String
    ): Pokemon

    @GET("pokemon-species/{id}")
    suspend fun getPokemonSpeciesById(
        @Path("id") pokemonId: String
    ): PokemonSpeciesResponse
}

object PokemonApi {
    private val json = Json {
        ignoreUnknownKeys = true
    }

    val services: PokemonApiService = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(
            json.asConverterFactory(
                "application/json".toMediaType()
            )
        )
        .build()
        .create(PokemonApiService::class.java)

}