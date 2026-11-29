package org.example.project.presentation.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime
import org.example.project.presentation.states.EventState
import org.example.project.presentation.states.TaskState
import org.example.project.presentation.viewModels.HomeViewModel
import org.example.project.presentation.viewModels.TasksViewModel
import org.example.project.presentation.views.element.Calendar
import org.example.project.presentation.views.element.EventList
import org.example.project.presentation.views.element.Task
import org.example.project.presentation.views.element.TaskList
import org.example.project.presentation.views.theme.AppShapes
import org.example.project.presentation.views.theme.LavenderBackground
import org.example.project.presentation.views.theme.LavenderPrimaryContainer
import org.koin.compose.viewmodel.koinViewModel

@Composable
actual fun CalendarView(
    viewModel: HomeViewModel
){
    val items = listOf(
        EventState(1, "Lorem ipsum", LocalDate.parse("2025-08-17"), true,10,LocalTime.parse("17:30"),"Lorem ipsum dolor sit amet",true),
        EventState(2, "Lorem ipsum", LocalDate.parse("2025-08-17"), false,0,LocalTime.parse("17:30"),"Lorem ipsum dolor sit amet",true),
        EventState(3, "Lorem ipsum", LocalDate.parse("2025-08-17"), false,10,LocalTime.parse("17:30"),"Lorem ipsum dolor sit amet"),
        EventState(4, "Lorem ipsum", LocalDate.parse("2025-08-17"), false,10,LocalTime.parse("17:30"),"Lorem ipsum dolor sit amet"),
        EventState(5, "Lorem ipsum", LocalDate.parse("2025-08-17"), false,10,LocalTime.parse("17:30"),"Lorem ipsum dolor sit amet")
    )

    Row(
        Modifier.padding(30.dp,10.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(Modifier.weight(1f).padding(20.dp)) { EventList(items) }
        Spacer(Modifier.weight(0.3f))
        Column(Modifier.weight(1f)) {
            Calendar({})
            Column(
                Modifier.fillMaxWidth().padding(20.dp,0.dp).clip(AppShapes.large).background(LavenderPrimaryContainer).padding(15.dp)
            ) {
                Row(Modifier.fillMaxWidth().clip(AppShapes.large).background(LavenderPrimaryContainer),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text("Crear Evento", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                }
                Box(
                    Modifier.fillMaxWidth().defaultMinSize(0.dp,100.dp).padding(top = 15.dp).background(LavenderBackground,AppShapes.large)
                ){
                    CreateEventView(koinViewModel(),{})
                }
            }
        }
    }

}