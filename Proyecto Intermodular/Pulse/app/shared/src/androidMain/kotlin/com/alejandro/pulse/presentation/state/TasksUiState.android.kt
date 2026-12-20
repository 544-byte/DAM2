package com.alejandro.pulse.presentation.state

actual interface TasksUiState {
    actual data object Loading : TasksUiState
    actual data object Empty : TasksUiState
    actual data class Success actual constructor(actual val tasks: List<TaskState>) :
        TasksUiState

    actual data class Error actual constructor(actual val message: String) :
        TasksUiState
}