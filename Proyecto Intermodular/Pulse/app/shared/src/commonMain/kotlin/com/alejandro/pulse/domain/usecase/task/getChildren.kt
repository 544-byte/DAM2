package com.alejandro.pulse.domain.usecase.task

import com.alejandro.pulse.domain.model.TaskModel
import com.alejandro.pulse.domain.repository.TaskRepository

class GetChildren(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(id : Long) : List<TaskModel> {
        return repository.getChildren(id)
    }
}