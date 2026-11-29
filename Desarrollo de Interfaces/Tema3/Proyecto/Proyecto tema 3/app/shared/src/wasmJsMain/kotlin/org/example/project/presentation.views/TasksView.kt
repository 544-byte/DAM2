package org.example.project.presentation.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.presentation.viewModels.TasksViewModel
import org.example.project.presentation.views.element.Task
import org.koin.compose.viewmodel.koinViewModel

@Composable
actual fun TasksView(
    viewModel: TasksViewModel,
    onNavigateToEdit: (String) -> Unit
){
    val uiState = viewModel.uiState.collectAsState().value

    LazyColumn(
        Modifier.fillMaxSize().padding(20.dp).padding(top = 40.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(uiState.items){ task ->
            Task(task, { onNavigateToEdit(task.id.toString()) })
        }
    }
}