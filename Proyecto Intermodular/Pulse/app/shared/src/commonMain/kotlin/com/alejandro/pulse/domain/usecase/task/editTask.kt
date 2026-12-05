package com.alejandro.pulse.domain.usecase.task

import com.alejandro.pulse.domain.model.TaskModel
import com.alejandro.pulse.domain.repository.TaskRepository

class EditTask(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(task : TaskModel) {
        repository.editTask(task)
    }
}