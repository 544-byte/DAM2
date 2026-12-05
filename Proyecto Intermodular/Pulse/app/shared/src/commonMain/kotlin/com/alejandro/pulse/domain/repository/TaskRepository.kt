package com.alejandro.pulse.domain.repository

import com.alejandro.pulse.domain.model.TaskModel

interface TaskRepository {

    fun createTask(task : TaskModel)

    fun getTaskList() : List<TaskModel>
    fun getRootTasks(): List<TaskModel>
    fun getChildren(id : Long) : List<TaskModel>
    fun getTask(id : Long): TaskModel?

    fun editTask(task : TaskModel)

    fun deleteTask(id: Long)

}