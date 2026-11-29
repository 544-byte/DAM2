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

class HomeViewModel() : ViewModel() {
    private val _uiState = MutableStateFlow((HomeUiState()))
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        _uiState.update {
            var items = listOf(
                EventState(1, "Lorem ipsum", LocalDate.parse("2025-08-17"), true,10,LocalTime.parse("17:30"),"Lorem ipsum dolor sit amet",true),
                EventState(2, "Lorem ipsum", LocalDate.parse("2025-08-17"), false,10,LocalTime.parse("17:30"),"Lorem ipsum dolor sit amet")
            )
            it.copy(items= items)
        }
    }
}