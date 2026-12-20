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
import com.alejandro.pulse.presentation.state.newTaskUiState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import kotlinx.serialization.descriptors.SerialDescriptor

class TasksViewModel(private val useCases: TaskUseCases) : ViewModel() {
    private val _uiState = MutableStateFlow<TasksUiState>((TasksUiState.Loading))
    val uiState: StateFlow<TasksUiState> = _uiState.asStateFlow()

    private val _newTaskState = MutableStateFlow(newTaskUiState())
    val newTaskState : StateFlow<newTaskUiState> = _newTaskState.asStateFlow()

    init {
        loadTasks()
    }

    fun loadTasks(){
        _uiState.value = TasksUiState.Loading
        viewModelScope.launch {
            try{
                val tasks = useCases.getRootTasks().map {
                    if (it.childrenIds.isNullOrEmpty()) it.toState()
                    else it.copy(completedTasks = useCases.getChildren(it.id).count{ it.completed }).toState()
                }
                _uiState.value = if (tasks.isEmpty()) TasksUiState.Empty else TasksUiState.Success(tasks)
            }
            catch (e : CancellationException){
                throw e
            } catch (e : Exception) {
                _uiState.value = TasksUiState.Error(e.toString())
            }
        }
    }

    fun createTask(){
        val newTask = newTaskState.value
        var task = TaskModel(
            title = newTask.title,
            description = newTask.description,
            deadline = newTask.deadline,
            projectId = newTask.projectId,
            parentId = newTask.parentId
        )
        viewModelScope.launch {
            useCases.createTask(task)
            loadTasks()
        }
    }

}