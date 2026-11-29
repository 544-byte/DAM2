package org.example.project.presentation.views.menus

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import org.example.project.presentation.views.NavController
import org.example.project.presentation.views.Views
import org.example.project.presentation.views.navToView
import org.example.project.presentation.views.theme.AppShapes
import org.example.project.presentation.views.theme.LavenderPrimary
import org.example.project.presentation.views.theme.LavenderPrimaryContainer


@Composable
fun AndroidTopBar(){
    Row(
        modifier = Modifier.fillMaxWidth().background(LavenderPrimaryContainer).padding(10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = {}, content = {Icon(Icons.Default.Person,"")})
        Text(
            text = "15:37",
            fontSize = 25.sp,
            fontWeight = FontWeight.W900,
            letterSpacing = 1.sp
        )
        IconButton(onClick = {}, content = {Icon(Icons.Default.Settings,"")})
    }
}

@Composable
fun AndroidMenu(){
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        topBar = { AndroidTopBar() },
        bottomBar = {
            NavigationBar(containerColor = LavenderPrimaryContainer){
                Views.entries.forEach { view ->
                    val selected = currentDestination?.hierarchy?.any { it.route == view.route } == true
                    NavigationBarItem(
                        icon = { Icon(view.icono, contentDescription = "") },
                        selected = selected,
                        onClick = { navController.navToView(view.route) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavController(navController,Modifier.padding(innerPadding))
    }
}