package org.example.project.presentation.viewModels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime
import org.example.project.presentation.states.EventState
import org.example.project.presentation.states.HomeUiState
import org.example.project.presentation.states.TaskState
import org.example.project.presentation.states.TasksUiState

class EditTaskViewModel() : ViewModel() {
    private val _uiState = MutableStateFlow((TaskState()))
    val uiState: StateFlow<TaskState> = _uiState.asStateFlow()

}