package com.alejandro.pulse.domain.usecase.task

import com.alejandro.pulse.domain.repository.TaskRepository

class DeleteTask(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(id : Long) {
        repository.deleteTask(id)
    }
}