package org.example.project.presentation.states

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime

data class EventState(
    val id : Long,
    val title: String,
    val date : LocalDate,
    val alert : Boolean,
    val reminderMinutes : Int,
    val hour : LocalTime?,
    val description: String?,
    var expanded : Boolean = false
)
