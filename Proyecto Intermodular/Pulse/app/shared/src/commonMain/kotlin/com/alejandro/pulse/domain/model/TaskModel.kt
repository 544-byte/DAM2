package com.alejandro.pulse.domain.model

import kotlinx.datetime.LocalDate

data class TaskModel(
    val id : Long = -1,
    val title: String = "",
    var completed : Boolean = false,
    val description: String? = "",
    val deadline : LocalDate? = null,
    val projectId : Long? = null,
    val parentId : Long? = null,
    val childrenIds: List<Long>? = null,
    val completedTasks : Int? = null
) {
    fun completionProgress() : Float? {
        if (childrenIds?.isEmpty() == true) {
            return null
        }
        return completedTasks!!.toFloat() / childrenIds!!.size
    }
}
