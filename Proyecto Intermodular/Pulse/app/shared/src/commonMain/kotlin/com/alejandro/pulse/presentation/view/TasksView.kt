package com.alejandro.pulse.presentation.view

import androidx.compose.runtime.Composable
import com.alejandro.pulse.presentation.viewmodel.TasksViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
expect fun TasksView(
    viewModel: TasksViewModel = koinViewModel(),
    onNavigateToEdit: (String) -> Unit = {}
)