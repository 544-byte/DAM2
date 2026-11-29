package org.example.project.presentation.views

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.project.presentation.states.TaskState
import org.example.project.presentation.viewModels.TasksViewModel
import org.example.project.presentation.views.element.Calendar
import org.example.project.presentation.views.element.EventList
import org.example.project.presentation.views.element.Task
import org.example.project.presentation.views.element.TaskList
import org.example.project.presentation.views.theme.AppShapes
import org.example.project.presentation.views.theme.LavenderBackground
import org.example.project.presentation.views.theme.LavenderPrimaryContainer
import org.koin.compose.viewmodel.koinViewModel

@Composable
actual fun TasksView(
    viewModel: TasksViewModel,
    onNavigateToEdit: (String) -> Unit
){
    val items = listOf(
        TaskState(1, "Lorem ipsum", "",true,false),
        TaskState(2, "Lorem ipsum", "",true,false),
        TaskState(3, "Lorem ipsum", "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Donec dictum hendrerit magna, semper aliquet lorem varius ac. Quisque fringilla, justo id gravida porta",
            true,true),
        TaskState(4, "Lorem ipsum", "",true,false),
        TaskState(5, "Lorem ipsum", "",true,false)
    )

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
                    EditTaskView(koinViewModel(),"0",{})
                }
            }
        }
    }

}