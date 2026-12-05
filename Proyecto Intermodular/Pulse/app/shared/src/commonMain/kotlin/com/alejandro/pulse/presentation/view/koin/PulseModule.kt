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
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val pulseModule = module {

    single<TaskRepository> { TaskRepositoryImplementation() }

    // region TaskUseCases
    factory { CreateTask(get()) }
    factory { GetTaskList(get()) }
    factory { GetRootTasks(get()) }
    factory { GetChildren(get()) }
    factory { GetTask(get()) }
    factory { EditTask(get()) }
    factory { DeleteTask(get()) }

    single {
        TaskUseCases(
            createTask = get(),
            getTaskList = get(),
            getRootTasks = get(),
            getChildren = get(),
            getTask = get(),
            editTasks = get(),
            deleteTask = get()
        )
    }
    // endregion

    viewModelOf(::HomeViewModel)
    viewModelOf(::TasksViewModel)
    viewModelOf(::EditTaskViewModel)


}