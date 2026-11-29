package org.example.project.presentation.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import org.example.project.presentation.viewModels.HomeViewModel
import org.example.project.presentation.views.element.Calendar
import org.example.project.presentation.views.element.EventList
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HomeView(
    viewModel: HomeViewModel = koinViewModel(),
    gotoNewEvent : () -> Unit
){
    val uiState = viewModel.uiState.collectAsState().value

    Column(
        verticalArrangement = Arrangement.spacedBy(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Calendar(gotoNewEvent)
        EventList(uiState.items)
    }
}