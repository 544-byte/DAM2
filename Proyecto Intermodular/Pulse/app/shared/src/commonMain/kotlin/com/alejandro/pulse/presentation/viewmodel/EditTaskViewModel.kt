package com.alejandro.pulse.presentation.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.alejandro.pulse.presentation.state.TaskState

class EditTaskViewModel() : ViewModel() {
    private val _uiState = MutableStateFlow((TaskState()))
    val uiState: StateFlow<TaskState> = _uiState.asStateFlow()

}