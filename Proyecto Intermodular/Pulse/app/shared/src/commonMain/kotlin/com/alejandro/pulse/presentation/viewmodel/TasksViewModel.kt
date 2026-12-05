package com.alejandro.pulse.presentation.viewmodel

import androidx.compose.ui.text.intl.Locale
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alejandro.pulse.domain.model.TaskModel
import com.alejandro.pulse.domain.usecase.TaskUseCases
import com.alejandro.pulse.presentation.mapper.toState
import com.alejandro.pulse.presentation.state.TaskState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import com.alejandro.pulse.presentation.state.TasksUiState
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import kotlinx.serialization.descriptors.SerialDescriptor

class TasksViewModel(private val useCases: TaskUseCases) : ViewModel() {
    private val _uiState = MutableStateFlow((TasksUiState()))
    val uiState: StateFlow<TasksUiState> = _uiState.asStateFlow()

    init {
        loadTasks()
    }

    fun loadTasks(){
        viewModelScope.launch {
            _uiState.update { current ->
                current.copy(items = useCases.getRootTasks().map {
                    if (it.childrenIds.isNullOrEmpty()) it.toState()
                    else it.copy(completedTasks = useCases.getChildren(it.id).filter { child -> child.completed }.size).toState()
                })
            }
        }
    }

    fun createTask(title: String, description : String?, deadline: LocalDate?, parentId : Long?, projectId: Long?){
        var task = TaskModel(
            title = title,
            description = description,
            deadline = deadline,
            projectId = projectId,
            parentId = parentId
        )
        viewModelScope.launch {
            useCases.createTask(task)
            loadTasks()
        }
    }

}