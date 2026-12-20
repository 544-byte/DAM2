package com.alejandro.pulse.presentation.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alejandro.pulse.presentation.state.TaskState
import com.alejandro.pulse.presentation.state.TasksUiState
import com.alejandro.pulse.presentation.view.element.FieldEdit
import com.alejandro.pulse.presentation.viewmodel.TasksViewModel
import com.alejandro.pulse.presentation.view.element.Task
import com.alejandro.pulse.presentation.view.theme.AppShapes
import com.alejandro.pulse.presentation.view.theme.LavenderBackground
import com.alejandro.pulse.presentation.view.theme.LavenderOutline
import com.alejandro.pulse.presentation.view.theme.LavenderPrimary
import com.alejandro.pulse.presentation.view.theme.LavenderPrimaryContainer
import org.koin.compose.viewmodel.koinViewModel

@Composable
actual fun TasksView(
    viewModel: TasksViewModel,
    onNavigateToEdit: (String) -> Unit
){
    val uiState by viewModel.uiState.collectAsState()
    val newTaskState by viewModel.newTaskState.collectAsState()
    when (uiState) {
        TasksUiState.Empty -> {
            Text("Empty")
        }
        is TasksUiState.Error -> {
            val actualState = uiState as TasksUiState.Error
            Text(actualState.message)
        }
        TasksUiState.Loading -> {
            Text("Loading...")
        }
        is TasksUiState.Success -> {
            val actualState = uiState as TasksUiState.Success
            val items = actualState.tasks

            Row(
                Modifier.padding(30.dp,10.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(Modifier.weight(1f).padding(20.dp)) {
                    LazyColumn(
                        Modifier.fillMaxSize().padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        items(items){ task ->
                            Task(task, {})
                        }
                    }
                }
                Spacer(Modifier.weight(0.3f))
                Column(Modifier.weight(1f).padding(20.dp)) {
                    Column(
                        Modifier.fillMaxWidth().clip(AppShapes.large).background(LavenderPrimaryContainer).padding(15.dp)
                    ) {
                        Row(Modifier.fillMaxWidth().clip(AppShapes.large).background(LavenderPrimaryContainer),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text("Crear Tarea", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                        }
                        Box(
                            Modifier.fillMaxWidth().defaultMinSize(0.dp,100.dp).padding(top = 15.dp).background(LavenderBackground,AppShapes.large)
                        ){
                            Column(
                                Modifier.fillMaxSize().padding(20.dp).padding(top = 40.dp),
                                verticalArrangement = Arrangement.SpaceBetween,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Column(
                                    verticalArrangement = Arrangement.spacedBy(30.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    FieldEdit("Título", newTaskState.title)
                                    FieldEdit("Descripción", newTaskState.description ?: "", singleLine = false)
                                }
                                Row(Modifier.fillMaxWidth().padding(20.dp,30.dp),horizontalArrangement = Arrangement.End) {
                                    IconButton(
                                        {viewModel.createTask()},
                                        Modifier.size(55.dp),
                                        colors = IconButtonDefaults.iconButtonColors().copy(containerColor = LavenderPrimary, contentColor = LavenderBackground)
                                    ){
                                        Icon(Icons.Default.Save,"", Modifier.padding(12.dp).fillMaxSize())
                                    }
                                    Spacer(Modifier.width(20.dp))
                                    IconButton(
                                        {onNavigateBack()},
                                        Modifier.size(55.dp),
                                        colors = IconButtonDefaults.iconButtonColors().copy(containerColor = LavenderPrimaryContainer, contentColor = LavenderOutline)
                                    ){
                                        Icon(Icons.Default.DeleteOutline,"", Modifier.padding(12.dp).fillMaxSize())
                                    }
                                }
                            }

                            EditTaskView(koinViewModel(), "0", {})
                        }
                    }
                }
            }

        }
    }
}