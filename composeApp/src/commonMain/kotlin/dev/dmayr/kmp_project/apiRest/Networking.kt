package dev.dmayr.kmp_project.apiRest

import dev.dmayr.kmp_project.cleanArch.data.dto.PokemonApiDTO
import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig
import io.ktor.client.call.body
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.logging.SIMPLE
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class Networking {
    private val client = HttpClient(getHttpClientEngine()) {
        configHttpclient()
    }

    suspend fun greeting(): String {
        val response = client.get("https://pokeapi.com/api/v2/pokemon/")
        return response.bodyAsText()
    }

    suspend fun fetch(): PokemonApiDTO {
        return client.get("https://pokeapi.com/api/v2/pokemon/").body()
    }

    fun HttpClientConfig<*>.configHttpclient() {
        install(Logging) {
            logger = Logger.SIMPLE
            level = LogLevel.ALL
        }

        install(ContentNegotiation) {
            json(
                json = Json {
                    prettyPrint = true
                    coerceInputValues = true
                    ignoreUnknownKeys = true
                }
            )
        }
    }
}

expect fun getHttpClientEngine(): HttpClientEngine
