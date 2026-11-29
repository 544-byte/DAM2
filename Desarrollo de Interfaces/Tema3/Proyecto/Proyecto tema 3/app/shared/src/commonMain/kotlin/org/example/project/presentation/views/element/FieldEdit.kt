package org.example.project.presentation.views.element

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
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.project.presentation.states.TaskState
import org.example.project.presentation.views.theme.AppShapes
import org.example.project.presentation.views.theme.LavenderBackground
import org.example.project.presentation.views.theme.LavenderOutline
import org.example.project.presentation.views.theme.LavenderPrimaryContainer
import org.example.project.presentation.views.theme.LavenderSecondaryContainer

@Preview
@Composable
fun FieldEdit(
    title : String = "title",
    value : String = "value",
    enabled: Boolean = true,
    readOnly: Boolean = false,
    singleLine : Boolean = true,
    minHeight : Dp = 0.dp
){
    var value by remember { mutableStateOf(value) }

    Column {
        Text(
            title,
            modifier = Modifier.padding(15.dp,5.dp),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        BasicTextField(
            modifier = Modifier.fillMaxWidth().defaultMinSize(0.dp,minHeight),
            value = value,
            onValueChange = {it : String -> value = it},
            enabled = enabled,
            readOnly = readOnly,
            singleLine = singleLine,
            textStyle = TextStyle(
                fontSize = 18.sp,
                color = LavenderOutline,
                fontWeight = FontWeight.Bold
            ),
            cursorBrush = SolidColor(LavenderOutline),
            decorationBox = { innerTextField: @Composable () -> Unit ->
                Box(
                    modifier = Modifier
                        .background(
                            color = LavenderSecondaryContainer,
                            shape = RoundedCornerShape(10.dp)
                        )
                        .border(
                            width = 4.dp,
                            color = LavenderOutline,
                            shape = RoundedCornerShape(10.dp)
                        )
                        .padding(horizontal = 4.dp),
                    contentAlignment = Alignment.TopStart
                ) {
                    Box(Modifier.padding(20.dp)) { innerTextField() }
                }
            }
        )
    }
}