package org.example.project.presentation.views.element

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import org.example.project.presentation.states.EventState
import org.example.project.presentation.states.TaskState
import org.example.project.presentation.viewModels.TasksViewModel
import org.example.project.presentation.views.theme.AppShapes
import org.example.project.presentation.views.theme.LavenderBackground
import org.example.project.presentation.views.theme.LavenderOutline
import org.example.project.presentation.views.theme.LavenderPrimary
import org.example.project.presentation.views.theme.LavenderPrimaryContainer
import org.example.project.presentation.views.theme.LavenderSecondaryContainer

@Composable
fun TaskList(
    onNavigateToEdit : (String) -> Unit = {}
){

    val items = listOf<TaskState>(
        TaskState(1,"Lorem ipsum", "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Donec dictum hendrerit magna, semper aliquet lorem varius ac. Quisque fringilla, justo id gravida porta",
            true,true),
        TaskState(2,"Lorem ipsum", "boo",true,false),
        TaskState(3,"Lorem ipsum","",true,false)
    )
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
                Task(task,{ onNavigateToEdit(task.id.toString()) })
            }
        }
    }
}