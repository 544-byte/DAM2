package com.alejandro.pulse.presentation.view

import androidx.compose.runtime.Composable
import com.alejandro.pulse.presentation.viewmodel.EditTaskViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
expect fun EditTaskView(
    viewModel: EditTaskViewModel = koinViewModel(),
    taskId: String,
    onNavigateBack : () -> Unit
)