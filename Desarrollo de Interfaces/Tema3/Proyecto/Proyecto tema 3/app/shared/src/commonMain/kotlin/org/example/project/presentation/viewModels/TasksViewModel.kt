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

class TasksViewModel() : ViewModel() {
    private val _uiState = MutableStateFlow((TasksUiState()))
    val uiState: StateFlow<TasksUiState> = _uiState.asStateFlow()

    init {
        _uiState.update {
            var items = listOf(
                TaskState(1, "Lorem ipsum", "",true,false),
                TaskState(2, "Lorem ipsum", "",true,false),
                TaskState(3, "Lorem ipsum", "",true,false),
                TaskState(4, "Lorem ipsum", "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Donec dictum hendrerit magna, semper aliquet lorem varius ac. Quisque fringilla, justo id gravida porta",
                    true,true),
            )
            it.copy(items= items)
        }
    }
}