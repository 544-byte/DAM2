package org.example.project

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import org.example.project.presentation.views.NavController
import org.example.project.presentation.views.menus.AndroidMenu
import org.example.project.presentation.views.menus.AndroidTopBar


@Composable
actual fun PrincipalMenu(navController: NavHostController) {
    AndroidMenu()
}