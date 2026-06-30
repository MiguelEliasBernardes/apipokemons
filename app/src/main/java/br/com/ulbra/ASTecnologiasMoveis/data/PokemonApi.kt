package br.com.ulbra.ASTecnologiasMoveis.data

import retrofit2.http.GET
import retrofit2.http.Path

interface PokemonApi {
    @GET("pokemon?limit=20")
    suspend fun listarPokemons(): PokemonListResponse

    @GET("pokemon/{id}")
    suspend fun buscarPokemon(@Path("id") id: Int): PokemonResponse
}