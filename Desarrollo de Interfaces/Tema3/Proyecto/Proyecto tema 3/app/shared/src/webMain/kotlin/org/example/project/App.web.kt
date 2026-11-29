package org.example.project

import androidx.navigation.NavHostController
import org.example.project.presentation.views.NavController

@androidx.compose.runtime.Composable
actual fun PrincipalMenu(navController: NavHostController) {
    NavController(navController)
}