package com.alejandro.pulse.presentation.state

sealed interface TasksUiState {
    data object Loading : TasksUiState
    data object Empty : TasksUiState
    data class Success(
        val tasks : List<TaskState>
    ) : TasksUiState
    data class Error(
        val message : String
    ) : TasksUiState
}