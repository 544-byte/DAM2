package org.example.project

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import org.example.project.presentation.views.menus.AndroidMenu
import org.example.project.presentation.views.menus.JavaMenu


@Composable
actual fun PrincipalMenu(navController: NavHostController) {
    JavaMenu()
}