package com.alejandro.pulse.data.repository

import com.alejandro.pulse.data.dto.TaskDTO
import com.alejandro.pulse.data.mapper.toDto
import com.alejandro.pulse.data.mapper.toModel
import com.alejandro.pulse.domain.model.TaskModel
import com.alejandro.pulse.domain.repository.TaskRepository

class TaskRepositoryImplementation : TaskRepository {

    var items = mutableListOf<TaskDTO>(
        TaskDTO()
    )
    var lastId : Long = items.maxOfOrNull { it.id } ?: 0

    override fun createTask(task: TaskModel) {
        lastId++
        items.add(task.toDto().copy(id=lastId))
    }

    override fun getTaskList(): List<TaskModel> {
        return items.map { it.toModel() }
    }

    override fun getRootTasks(): List<TaskModel> {
        return items.filter { it.parentId == null } .map { it.toModel() }
    }

    override fun getChildren(id: Long): List<TaskModel> {
        return items.filter { it.parentId == id }.map { it.toModel() }
    }

    override fun getTask(id: Long): TaskModel? {
        return items.firstOrNull { it.id == id }?.toModel()
    }

    override fun editTask(task: TaskModel) {
        val index = items.indexOfFirst { it.id == task.id }
        if (index != -1) {
            items[index] = task.toDto()
        } else {
            createTask(task)
        }
    }

    override fun deleteTask(id: Long) {
        items.removeAt(items.indexOfFirst { it.id == id })
    }

}