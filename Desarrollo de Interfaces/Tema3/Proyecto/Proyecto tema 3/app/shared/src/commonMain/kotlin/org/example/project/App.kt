package org.example.project

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import org.example.project.presentation.views.theme.AppTheme
import org.example.project.presentation.views.koin.pulseModule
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