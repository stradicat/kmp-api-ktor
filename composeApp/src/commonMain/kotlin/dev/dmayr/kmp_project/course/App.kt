package dev.dmayr.kmp_project.course

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.dmayr.kmp_project.apiRest.Networking
import dev.dmayr.kmp_project.cleanArch.data.dto.PokemonApiDTO
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        PokedexApp()
    }
}

@Composable
fun PokedexApp() {
    var anyNumber = 5

    LaunchedEffect(anyNumber) {
        val greeting: PokemonApiDTO = Networking().fetch()
        println(greeting)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(26.dp)
    ) {

    }

    anyNumber = 1
    anyNumber = 2
    anyNumber = 3
}
