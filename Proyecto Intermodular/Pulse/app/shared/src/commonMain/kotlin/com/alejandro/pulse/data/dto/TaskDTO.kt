package com.alejandro.pulse.data.dto

import kotlinx.datetime.LocalDate

data class TaskDTO(
    val id : Long = -1,
    val title: String = "",
    var completed : Boolean = false,
    val description: String? = null,
    val deadline : LocalDate? = null,
    val projectId : Long? = null,
    val parentId : Long? = null,
    val childrenIds: String = ""
)
