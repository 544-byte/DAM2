package com.alejandro.pulse.presentation.view.koin

import com.alejandro.pulse.data.repository.TaskRepositoryImplementation
import com.alejandro.pulse.domain.repository.TaskRepository
import com.alejandro.pulse.domain.usecase.TaskUseCases
import com.alejandro.pulse.domain.usecase.task.CreateTask
import com.alejandro.pulse.domain.usecase.task.DeleteTask
import com.alejandro.pulse.domain.usecase.task.EditTask
import com.alejandro.pulse.domain.usecase.task.GetChildren
import com.alejandro.pulse.domain.usecase.task.GetRootTasks
import com.alejandro.pulse.domain.usecase.task.GetTask
import com.alejandro.pulse.domain.usecase.task.GetTaskList
import com.alejandro.pulse.presentation.viewmodel.EditTaskViewModel
import com.alejandro.pulse.presentation.viewmodel.HomeViewModel
import com.alejandro.pulse.presentation.viewmodel.TasksViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val pulseModule = module {

    singleOf(::TaskRepositoryImplementation) bind TaskRepository::class

    // region TaskUseCases
    factoryOf(::CreateTask)
    factoryOf(::GetTaskList)
    factoryOf(::GetRootTasks)
    factoryOf(::GetChildren)
    factoryOf(::GetTask)
    factoryOf(::EditTask)
    factoryOf(::DeleteTask)

    singleOf(::TaskUseCases)
    // endregion
    
    viewModelOf(::HomeViewModel)
    viewModelOf(::TasksViewModel)
    viewModelOf(::EditTaskViewModel)


}