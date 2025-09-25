package dev.dmayr.kmp_project.cleanArch.data.dto

import kotlinx.serialization.Serializable

@Serializable
class PokemonApiDTO(
    val count: Int,
    val next: String,
    val previous: Any,
    val results: List<PokemonResult>
) {
    @Serializable
    data class PokemonResult(
        val name: String,
        val url: String
    )
}
