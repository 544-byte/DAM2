package org.example.project.presentation.views.koin

import org.example.project.presentation.viewModels.EditTaskViewModel
import org.example.project.presentation.viewModels.HomeViewModel
import org.example.project.presentation.viewModels.TasksViewModel
import org.example.project.presentation.views.EditTaskView
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val pulseModule = module {
    viewModelOf(::HomeViewModel)
    viewModelOf(::TasksViewModel)
    viewModelOf(::EditTaskViewModel)


}