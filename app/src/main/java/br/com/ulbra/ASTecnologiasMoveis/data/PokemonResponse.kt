package br.com.ulbra.ASTecnologiasMoveis.data

import br.com.ulbra.ASTecnologiasMoveis.model.Pokemon
import kotlinx.serialization.Serializable

@Serializable
data class PokemonResponse(
    val id: Int = 0,
    val name: String = "",
    val url: String = "",
)

@Serializable
data class PokemonListResponse(
    val results: List<PokemonResponse>
)

fun PokemonResponse.toPokemon(): Pokemon {
    val pokemonId = if (id != 0) id else url.trimEnd('/').substringAfterLast('/').toIntOrNull() ?: 0
    return Pokemon(
        id = pokemonId,
        nome = name,
        imagemUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/$pokemonId.png"
    )
}