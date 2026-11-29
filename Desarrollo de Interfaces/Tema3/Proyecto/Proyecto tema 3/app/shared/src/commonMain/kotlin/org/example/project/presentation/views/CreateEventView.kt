package org.example.project.presentation.views

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.project.presentation.states.TaskState
import org.example.project.presentation.viewModels.EditTaskViewModel
import org.example.project.presentation.viewModels.HomeViewModel
import org.example.project.presentation.viewModels.TasksViewModel
import org.example.project.presentation.views.element.FieldEdit
import org.example.project.presentation.views.theme.AppShapes
import org.example.project.presentation.views.theme.LavenderBackground
import org.example.project.presentation.views.theme.LavenderOutline
import org.example.project.presentation.views.theme.LavenderPrimary
import org.example.project.presentation.views.theme.LavenderPrimaryContainer
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.scope.ScopeID

@Composable
fun CreateEventView(
    viewModel: EditTaskViewModel = koinViewModel(),
    onNavigateBack : () -> Unit
){
    val uiState = viewModel.uiState.collectAsState().value

    var title by remember { mutableStateOf("Título del evento") }
    var description by remember { mutableStateOf("Descipción de el evento") }

    Column(
        Modifier.fillMaxSize().padding(20.dp).padding(top = 40.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(30.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            FieldEdit("Título", title)
            FieldEdit("Descripción", description, singleLine = false, minHeight = 150.dp)
        }
        Row (Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween){
            Row(
                verticalAlignment = Alignment.CenterVertically
            ){
                var min by remember { mutableStateOf(10) }
                var alert by remember { mutableStateOf(false) }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(Modifier.size(48.dp), contentAlignment = Alignment.BottomCenter) { Icon(Icons.Default.Alarm, "") }
                    Checkbox(alert, { alert = !alert })
                }
                BasicTextField(
                    modifier = Modifier.size(54.dp, 35.dp),
                    value = min.toString(),
                    onValueChange = { it : String -> try { min = if (min == 0) it.replace("0","").toInt() else it.toInt() } catch (e: Exception) {if (it.isEmpty()) min = 0}},
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    enabled = alert,
                    singleLine = true,
                    textStyle = TextStyle(
                        fontSize = 18.sp,
                        color = LavenderOutline.copy(alpha = if (alert) 1f else 0.4f),
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Bold
                    ),
                    cursorBrush = SolidColor(LavenderOutline),
                    decorationBox = { innerTextField ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    color = if (alert) LavenderBackground else LavenderPrimaryContainer.copy(alpha = 0.4f),
                                    shape = RoundedCornerShape(10.dp)
                                )
                                .border(
                                    width = 2.dp,
                                    color = if (alert) LavenderOutline else LavenderOutline.copy(alpha = 0.3f),
                                    shape = RoundedCornerShape(10.dp)
                                )
                                .padding(horizontal = 4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            innerTextField()
                        }
                    }
                )
            }
            Row(Modifier.padding(20.dp,30.dp)) {
                IconButton(
                    {onNavigateBack()},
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
    }
}

