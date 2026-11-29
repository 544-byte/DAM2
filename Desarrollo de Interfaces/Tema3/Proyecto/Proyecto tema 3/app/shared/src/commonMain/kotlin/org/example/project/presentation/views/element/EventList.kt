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
import org.example.project.presentation.states.EventState
import org.example.project.presentation.views.theme.AppShapes
import org.example.project.presentation.views.theme.LavenderBackground
import org.example.project.presentation.views.theme.LavenderOutline
import org.example.project.presentation.views.theme.LavenderPrimary
import org.example.project.presentation.views.theme.LavenderPrimaryContainer
import org.example.project.presentation.views.theme.LavenderSecondaryContainer

@Composable
fun EventList(items : List<EventState>){
    Column(Modifier.padding(20.dp,0.dp)) {
        Row(Modifier.fillMaxWidth().background(LavenderPrimaryContainer,RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)).padding(15.dp), horizontalArrangement = Arrangement.Center) { Text(
            "Eventos de hoy",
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
            items(items){ event ->
                EventItem(event)
            }
        }
    }
}

@Composable
private fun EventItem(
    event: EventState
) {
    var expanded by remember {mutableStateOf(event.expanded)}
    var min by remember { mutableStateOf(event.reminderMinutes) }
    var alert by remember { mutableStateOf(event.alert) }
    Column(
        Modifier.fillMaxWidth()
    ) {
        Row(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = if (!expanded) 16.dp else 0.dp ,bottomEnd = if (!expanded) 16.dp else 0.dp )).background(LavenderPrimaryContainer).padding(15.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = event.title,
                color = LavenderPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
            Row(Modifier.fillMaxHeight(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = event.hour?.toString() ?: "--:--",
                    color = LavenderPrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
                IconButton({expanded = !expanded},Modifier.size(25.dp)){
                    if (expanded) {
                        Icon(Icons.Default.ArrowDropDown, "")
                    } else {
                        Icon(Icons.Default.ArrowDropUp, "")
                    }
                }
            }
        }
        if (expanded) {
            Column(Modifier.fillMaxWidth().background(LavenderBackground)) {
                Row(Modifier.defaultMinSize(0.dp, 80.dp).padding(10.dp)) {
                    Text(
                        text = event.description.orEmpty(),
                        color = LavenderPrimary,
                        fontSize = 14.sp
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ){

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(48.dp), contentAlignment = Alignment.BottomCenter) { Icon(Icons.Default.Alarm, "") }
                        Checkbox(alert, { alert = !alert })
                    }
                    BasicTextField(
                        modifier = Modifier.size(54.dp, 35.dp),
                        value = if (min == 0) "" else min.toString(),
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
            }
        }
    }
}