package com.alejandro.pulse.presentation.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime
import com.alejandro.pulse.presentation.state.EventState
import com.alejandro.pulse.presentation.viewmodel.HomeViewModel
import com.alejandro.pulse.presentation.view.element.Calendar
import com.alejandro.pulse.presentation.view.element.EventList
import com.alejandro.pulse.presentation.view.element.TaskList

@Composable
actual fun HomeView(
    viewModel: HomeViewModel,
    gotoNewEvent : () -> Unit,
    gotoEditTask : (String) -> Unit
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
            TaskList(gotoEditTask)
        }
    }
}