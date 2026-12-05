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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.alejandro.pulse.presentation.viewmodel.TasksViewModel
import com.alejandro.pulse.presentation.view.element.Task
import com.alejandro.pulse.presentation.view.theme.AppShapes
import com.alejandro.pulse.presentation.view.theme.LavenderBackground
import com.alejandro.pulse.presentation.view.theme.LavenderPrimaryContainer
import org.koin.compose.viewmodel.koinViewModel

@Composable
actual fun TasksView(
    viewModel: TasksViewModel,
    onNavigateToEdit: (String) -> Unit
){
    val uiState by viewModel.uiState.collectAsState()
    val items = uiState.items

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
                    EditTaskView(koinViewModel(), "0", {})
                }
            }
        }
    }

}