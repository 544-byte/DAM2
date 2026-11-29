package org.example.project

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import org.example.project.presentation.views.menus.AndroidMenu


@Composable
actual fun PrincipalMenu(navController: NavHostController) {
    // cosas menus de Android (dentro del corchete de menu el nav controller)
    AndroidMenu()
}