package org.example.project

import androidx.navigation.NavHostController
import org.example.project.presentation.views.AppNavHost
import org.example.project.presentation.views.menus.JavaMenu

@androidx.compose.runtime.Composable
actual fun PrincipalMenu(navController: NavHostController) {
    JavaMenu()
}