package com.alejandro.pulse.presentation.view.element

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alejandro.pulse.presentation.state.TaskState
import com.alejandro.pulse.presentation.state.TasksUiState
import com.alejandro.pulse.presentation.view.theme.LavenderBackground
import com.alejandro.pulse.presentation.view.theme.LavenderPrimaryContainer
import com.alejandro.pulse.presentation.viewmodel.TasksViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun TaskList(
    onNavigateToEdit : (String) -> Unit = {},
    viewModel: TasksViewModel = koinViewModel()
){
    val uiState = viewModel.uiState.collectAsState()
    val items = (uiState.value as TasksUiState.Success).tasks


    Column(Modifier.padding(20.dp,0.dp)) {
        Row(Modifier.fillMaxWidth().background(LavenderPrimaryContainer,RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)).padding(15.dp), horizontalArrangement = Arrangement.Center) { Text(
            "Tareas pendientes",
            fontSize = 25.sp,
            fontWeight = FontWeight.W900)
        }

        LazyColumn(Modifier.background(
            Brush.verticalGradient(
                colorStops = arrayOf(
                    0.0f to LavenderPrimaryContainer.copy(alpha = 0.70f),
                    0.55f to LavenderPrimaryContainer.copy(alpha = 0.50f),
                    1.0f to LavenderBackground.copy(alpha = 0.20f)
                )
            ), RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)).padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ){
            items(items){ task ->
                Task(task, { onNavigateToEdit(task.id.toString()) })
            }
        }
    }
}