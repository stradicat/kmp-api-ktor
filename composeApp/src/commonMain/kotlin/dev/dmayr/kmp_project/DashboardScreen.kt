package dev.dmayr.kmp_project

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.dmayr.kmp_project.model.Event
import org.jetbrains.compose.ui.tooling.preview.Preview

@Preview
@Composable
fun DashboardScreen() {
    Header()
    Body()
    Carousel()
    Banner()
    Title()
    Footer()
}

@Composable
fun Header() {
    ProfileData()
}

@Composable
fun Body() {
    Title()
    Banner()
    Carousel()
}

@Composable
fun Carousel() {
    TODO("Not yet implemented")
}

@Composable
fun Banner() {
    TODO("Not yet implemented")
}

@Composable
fun Title() {
    TODO("Not yet implemented")
}

@Composable
fun Footer() {
    val events: List<Event> = List(12) {
        Event(
            title = "Event: $it",
            description = "Description: $it",
        )
    }

    events.forEach { eventTitle ->
        EventCard(title = eventTitle)
        Spacer(modifier = Modifier.height(28.dp))
    }

}

@Composable
fun ProfileData() {
    TODO("Not yet implemented")
}

@Composable
fun EventCard(title: Event) {
    Row {
        Text(
            modifier = Modifier
                .background(Color.White),
            text = "Event"
        )
    }
}
