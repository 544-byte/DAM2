package org.example.project.presentation.views.element

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import kotlinx.datetime.LocalDate
import org.example.project.presentation.views.navToView
import org.example.project.presentation.views.theme.AppShapes
import org.example.project.presentation.views.theme.AppTheme
import org.example.project.presentation.views.theme.LavenderBackground
import org.example.project.presentation.views.theme.LavenderOutline
import org.example.project.presentation.views.theme.LavenderPrimaryContainer
import org.example.project.presentation.views.theme.LavenderSecondary

val diasSemana = listOf<String>(
    "S", "M", "T", "W", "T", "F", "S"
)
val dias: List<LocalDate> = listOf(
    LocalDate(2025, 7, 27), LocalDate(2025, 7, 28), LocalDate(2025, 7, 29), LocalDate(2025, 7, 30), LocalDate(2025, 7, 31), LocalDate(2025, 8, 1), LocalDate(2025, 8, 2),
    LocalDate(2025, 8, 3), LocalDate(2025, 8, 4), LocalDate(2025, 8, 5), LocalDate(2025, 8, 6), LocalDate(2025, 8, 7), LocalDate(2025, 8, 8), LocalDate(2025, 8, 9),
    LocalDate(2025, 8, 10), LocalDate(2025, 8, 11), LocalDate(2025, 8, 12), LocalDate(2025, 8, 13), LocalDate(2025, 8, 14), LocalDate(2025, 8, 15), LocalDate(2025, 8, 16),
    LocalDate(2025, 8, 17), LocalDate(2025, 8, 18), LocalDate(2025, 8, 19), LocalDate(2025, 8, 20), LocalDate(2025, 8, 21), LocalDate(2025, 8, 22), LocalDate(2025, 8, 23),
    LocalDate(2025, 8, 24), LocalDate(2025, 8, 25), LocalDate(2025, 8, 26), LocalDate(2025, 8, 27), LocalDate(2025, 8, 28), LocalDate(2025, 8, 29), LocalDate(2025, 8, 30),
    LocalDate(2025, 8, 31), LocalDate(2025, 9, 1), LocalDate(2025, 9, 2), LocalDate(2025, 9, 3), LocalDate(2025, 9, 4), LocalDate(2025, 9, 5), LocalDate(2025, 9, 6)
)
val today = LocalDate(2025,8,17)

@Composable
fun Calendar(gotoNewEvent : () -> Unit){
    Column(Modifier.fillMaxWidth().padding(20.dp).background(LavenderPrimaryContainer, AppShapes.large),
        horizontalAlignment = Alignment.CenterHorizontally
        ){
        Row(Modifier.height(48.dp).fillMaxWidth().padding(end= 23.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Box(modifier = Modifier.size(48.dp).wrapContentSize()){Icon(Icons.Default.KeyboardArrowLeft,"")}
                Row(verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ){
                    Text("Aug")
                    Icon(Icons.Default.ArrowDropDown,"",Modifier.size(18.dp))
                }
                Box(modifier = Modifier.size(48.dp).wrapContentSize()){Icon(Icons.Default.KeyboardArrowRight,"")}
            }
            Row(verticalAlignment = Alignment.CenterVertically
            ) {
                Box(modifier = Modifier.size(48.dp).wrapContentSize()){Icon(Icons.Default.KeyboardArrowLeft,"")}
                Row(verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ){
                    Text("2025")
                    Icon(Icons.Default.ArrowDropDown,"",Modifier.size(18.dp))
                }
                Box(modifier = Modifier.size(48.dp).wrapContentSize()){Icon(Icons.Default.KeyboardArrowRight,"")}
                IconButton({gotoNewEvent()},modifier = Modifier.size(20.dp).wrapContentSize()){Icon(Icons.Default.EditNote,"")}

            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(7),
            Modifier.padding(12.dp,0.dp,12.dp,12.dp).background(LavenderBackground,AppShapes.large)
        ) {
            items(diasSemana){CalendarItem(it)}
            items(dias) {
                CalendarItem(it)
            }
        }
    }
}

@Composable
fun CalendarItem(diaSemana : String){
    Box(Modifier.size(40.dp), contentAlignment = Alignment.Center) {
        Text(diaSemana)
    }
}

@Composable
fun CalendarItem(dia : LocalDate){
    Box(Modifier.size(30.dp), contentAlignment = Alignment.Center) {
        Text(dia.day.toString(),
            modifier = Modifier.size(32.dp).background(if (dia.day == today.day) LavenderOutline else Color.White.copy(alpha = 0f),AppShapes.extraLarge).wrapContentHeight(),
            color = if (dia.month != today.month) LavenderOutline.copy(alpha = 0.36f) else if (dia.day == today.day) LavenderSecondary else LavenderOutline,
            textAlign = TextAlign.Center,
            fontSize = 14.sp
        )
    }
}

@Preview
@Composable
fun CalendarPreview(){
    AppTheme {
        Column(
            Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Calendar(gotoNewEvent = {})
        }
    }
}