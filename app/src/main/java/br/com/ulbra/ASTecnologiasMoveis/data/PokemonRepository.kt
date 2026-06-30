package br.com.ulbra.ASTecnologiasMoveis.data

import br.com.ulbra.ASTecnologiasMoveis.model.Pokemon
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class PokemonRepository {

    private val api: PokemonApi = Retrofit.Builder()
        .baseUrl("https://pokeapi.co/api/v2/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(PokemonApi::class.java)

    suspend fun listarPokemons(): List<Pokemon> {
        return api.listarPokemons().results.map { it.toPokemon() }
    }

    suspend fun buscarPokemon(id: Int): Pokemon {
        return api.buscarPokemon(id).toPokemon()
    }
}