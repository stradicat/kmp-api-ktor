package dev.dmayr.kmp_project.apiRest

import io.ktor.client.HttpClient
import io.ktor.client.request.get

class Networking {
    private val client = HttpClient()

    suspend fun greeting(): String {
        val response = client.get("https://pokeapi.com/api/v2/pokemon/")
        return response.toString()
    }
}
