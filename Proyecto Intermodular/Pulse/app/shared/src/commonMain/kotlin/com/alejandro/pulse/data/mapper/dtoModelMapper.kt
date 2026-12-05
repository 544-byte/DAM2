package com.alejandro.pulse.data.mapper

import com.alejandro.pulse.data.dto.TaskDTO
import com.alejandro.pulse.domain.model.TaskModel

fun TaskDTO.toModel() : TaskModel {
    return TaskModel(
        id = this.id,
        title = this.title,
        completed = this.completed,
        description = this.description,
        deadline = this.deadline,
        projectId = this.projectId,
        parentId = this.parentId,
        childrenIds = if (this.childrenIds.isEmpty()) emptyList() else this.childrenIds.split(",").map { childId -> childId.toLong()},
        completedTasks = null
    )
}

fun TaskModel.toDto() : TaskDTO {
    return TaskDTO(
        id = this.id,
        title = this.title,
        completed = this.completed,
        description = this.description,
        deadline = this.deadline,
        projectId = this.projectId,
        parentId = this.parentId,
        childrenIds = this.childrenIds?.joinToString(",") ?: ""
    )
}