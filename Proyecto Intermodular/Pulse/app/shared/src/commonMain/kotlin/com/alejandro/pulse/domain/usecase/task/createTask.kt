package com.alejandro.pulse.domain.usecase.task

import com.alejandro.pulse.domain.model.TaskModel
import com.alejandro.pulse.domain.repository.TaskRepository

class CreateTask(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(task: TaskModel) {
        repository.createTask(task)
    }
}