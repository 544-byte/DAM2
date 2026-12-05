package com.alejandro.pulse.domain.usecase.task

import com.alejandro.pulse.domain.model.TaskModel
import com.alejandro.pulse.domain.repository.TaskRepository

class GetTaskList(
    private val repository: TaskRepository
) {
    suspend operator fun invoke() : List<TaskModel> {
        return repository.getTaskList()
    }
}