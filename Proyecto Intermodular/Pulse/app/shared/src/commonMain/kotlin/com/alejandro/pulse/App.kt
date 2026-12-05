package com.alejandro.pulse

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.alejandro.pulse.presentation.view.theme.AppTheme
import com.alejandro.pulse.presentation.view.koin.pulseModule
import org.koin.compose.KoinApplication

@Composable
expect fun PrincipalMenu(navController : NavHostController)

@Composable
fun App() {
    val navController = rememberNavController()

    KoinApplication(application = {
        modules(pulseModule)
    }) {
        AppTheme{
            PrincipalMenu(navController)
        }
    }

}