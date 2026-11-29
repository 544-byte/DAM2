package org.example.project.presentation.views.menus

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.onClick
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import org.example.project.presentation.views.AppNavHost
import org.example.project.presentation.views.Views
import org.example.project.presentation.views.navToView
import org.example.project.presentation.views.theme.LavenderPrimaryContainer
import org.example.project.presentation.views.view

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun BurguerMenu(
    navController: NavHostController,
    currentDestination: NavDestination?
){
    var extended by remember { mutableStateOf(false) }
    NavigationRail(containerColor = LavenderPrimaryContainer) {
        Row(modifier = if (extended) Modifier.width(448.dp) else Modifier,
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavigationRailItem(
                icon = { Icon(Icons.Default.Menu, contentDescription = "") },
                selected = false,
                onClick = { extended = !extended }
            )
            if (extended) Text("Pulse", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        }
        Views.entries.forEach { view ->
            val selected = currentDestination?.hierarchy?.any { it.route == view.route } == true
            Row(modifier = Modifier.defaultMinSize(if (extended) 448.dp else 0.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                NavigationRailItem(
                    icon = { Icon(view.icon, contentDescription = "") },
                    selected = selected,
                    onClick = { navController.navToView(view.route) }
                )
                if (extended) Text(view.viewName, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
            }
        }
        Column(
            modifier = Modifier.fillMaxHeight().background(LavenderPrimaryContainer).padding(10.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = if (!extended) Alignment.CenterHorizontally else Alignment.Start
        ) {
            val selected = false
            Row(modifier = if (extended) Modifier.width(448.dp) else Modifier,
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                NavigationRailItem(
                    icon = { Icon(Icons.Default.Person, "") },
                    selected = selected,
                    onClick = { }
                )
                if (extended) Text("Perfil", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
            }
            Row(modifier = if (extended) Modifier.width(448.dp) else Modifier,
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                NavigationRailItem(
                    icon = { Icon(Icons.Default.Settings,"") },
                    selected = selected,
                    onClick = { }
                )
                if (extended) Text("Ajustes", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
            }
            Box(if (!extended) Modifier else Modifier.padding(start = 25.dp)) { Text(
                text = if (!extended) "15\n37" else "15:37, 17 Agosto 2025",
                fontSize = 25.sp,
                fontWeight = FontWeight.W900,
                letterSpacing = 1.sp
            ) }
        }
    }
}

@Composable
fun JavaMenu(){
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold { innerPadding ->
        Box() {
            AppNavHost(navController, Modifier.padding(innerPadding).padding(start = 80.dp))
            BurguerMenu(navController, currentDestination)

        }
    }
}