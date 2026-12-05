package com.alejandro.pulse.presentation.mapper

import com.alejandro.pulse.domain.model.TaskModel
import com.alejandro.pulse.presentation.state.TaskState

fun TaskModel.toState() : TaskState {
    return TaskState(
        id = this.id,
        title = this.title,
        completed = this.completed,
        description = this.description,
        deadline = this.deadline,
        projectId = this.projectId,
        parentId = this.parentId,
        childrenIds = this.childrenIds,
        completedTasks = this.completedTasks,
        completionProgress = this.completionProgress(),
        expanded = false
    )
}