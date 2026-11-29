package org.example.project.presentation.views.element

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.project.presentation.states.TaskState
import org.example.project.presentation.views.theme.AppShapes
import org.example.project.presentation.views.theme.LavenderBackground
import org.example.project.presentation.views.theme.LavenderPrimaryContainer

@Composable
fun Task(task : TaskState, onEditClick : () -> Unit ){
    var completed by remember { mutableStateOf(task.completed) }
    var expanded by remember { mutableStateOf(task.expanded) }

    Column(
        Modifier.fillMaxWidth().clip(AppShapes.large).background(LavenderPrimaryContainer).padding(15.dp)
    ) {
        Row(Modifier.fillMaxWidth().clip(AppShapes.large).background(LavenderPrimaryContainer),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Checkbox(checked = completed, onCheckedChange = {completed = !completed},modifier = Modifier.size(48.dp).wrapContentSize())
                Text(task.title, fontSize = 16.sp, fontWeight = FontWeight.Medium)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton({
                    onEditClick()
                },modifier = Modifier.size(40.dp).wrapContentSize()){Icon(Icons.Default.Edit,"")}
                Box(modifier = Modifier.size(40.dp).wrapContentSize()){Icon(Icons.Default.DeleteOutline,"")}
                IconButton(onClick = {expanded = !expanded},modifier = Modifier.size(40.dp).wrapContentSize(), enabled = if (task.description.isNullOrEmpty()) false else true ){Icon(if ( expanded) Icons.Default.ArrowDropUp else Icons.Default.ArrowDropDown,"")}
            }
        }
        if (expanded) {
            Box(
                Modifier.fillMaxWidth().defaultMinSize(0.dp,100.dp).padding(top = 15.dp).background(LavenderBackground,AppShapes.large).padding(10.dp)
            ){
                Text(task.description.orEmpty())
            }
        }
    }
}