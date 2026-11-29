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
expect fun HomeView(
    viewModel: HomeViewModel = koinViewModel(),
    gotoNewEvent : () -> Unit,
    gotoEditTask : (String) -> Unit
)