package com.alejandro.pulse.domain.usecase.task

import com.alejandro.pulse.domain.model.TaskModel
import com.alejandro.pulse.domain.repository.TaskRepository

class GetTask(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(id : Long) : TaskModel? {
        return repository.getTask(id)
    }
}