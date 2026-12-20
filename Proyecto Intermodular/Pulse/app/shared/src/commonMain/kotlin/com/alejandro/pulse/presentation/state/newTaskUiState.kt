package com.alejandro.pulse.presentation.state

import kotlinx.datetime.LocalDate

data class newTaskUiState(
    val title: String = "",
    val description: String? = "",
    val deadline : LocalDate? = null,
    val projectId : Long? = null,
    val parentId : Long? = null,
)