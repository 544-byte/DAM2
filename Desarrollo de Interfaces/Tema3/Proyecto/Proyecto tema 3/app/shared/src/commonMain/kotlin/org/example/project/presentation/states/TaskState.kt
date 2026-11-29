package org.example.project.presentation.states

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime

data class TaskState(
    val id : Long = -1,
    val title: String = "",
    val description: String? = "",
    var completed : Boolean = false,
    var expanded : Boolean = false
)
