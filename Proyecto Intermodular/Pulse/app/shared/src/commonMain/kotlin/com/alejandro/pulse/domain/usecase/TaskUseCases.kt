package com.alejandro.pulse.domain.usecase

import com.alejandro.pulse.domain.usecase.task.CreateTask
import com.alejandro.pulse.domain.usecase.task.DeleteTask
import com.alejandro.pulse.domain.usecase.task.EditTask
import com.alejandro.pulse.domain.usecase.task.GetChildren
import com.alejandro.pulse.domain.usecase.task.GetRootTasks
import com.alejandro.pulse.domain.usecase.task.GetTask
import com.alejandro.pulse.domain.usecase.task.GetTaskList

data class TaskUseCases(
    val createTask : CreateTask,
    val getTaskList : GetTaskList,
    val getRootTasks : GetRootTasks,
    val getChildren : GetChildren,
    val getTask : GetTask,
    val editTasks : EditTask,
    val deleteTask : DeleteTask,
)
