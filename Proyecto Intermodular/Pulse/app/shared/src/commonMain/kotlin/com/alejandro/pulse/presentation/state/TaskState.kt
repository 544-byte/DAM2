package com.alejandro.pulse.presentation.state

import kotlinx.datetime.LocalDate

data class TaskState(
    val id : Long = -1,
    val title: String = "",
    var completed : Boolean = false,
    val description: String? = "",
    val deadline : LocalDate? = null,
    val projectId : Long? = null,
    val parentId : Long? = null,
    val childrenIds: List<Long>? = null,
    val completedTasks : Int? = null,
    val completionProgress : Float? = null,
    var expanded : Boolean = false
)