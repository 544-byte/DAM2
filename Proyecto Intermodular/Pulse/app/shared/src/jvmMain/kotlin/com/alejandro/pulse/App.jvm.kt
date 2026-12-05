package com.alejandro.pulse

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.alejandro.pulse.presentation.view.menus.JavaMenu


@Composable
actual fun PrincipalMenu(navController: NavHostController) {
    JavaMenu()
}