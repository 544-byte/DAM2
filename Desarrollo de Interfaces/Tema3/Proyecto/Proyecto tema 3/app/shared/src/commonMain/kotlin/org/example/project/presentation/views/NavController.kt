package org.example.project.presentation.views

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Workspaces
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.savedstate.read
import kotlin.collections.listOf

enum class Views(
    val route: String,
    val icono: ImageVector
) {
    HOME("home",  Icons.Default.Home),
    CALENDAR("calendar",  Icons.Default.CalendarMonth),
    TASKS("tasks", Icons.Default.Checklist),
    PROJECTS("projects",  Icons.Default.Workspaces),
    JOURNAL("journal",  Icons.Default.MenuBook)
}

fun NavHostController.navToView(ruta: String) {
    this.navigate(ruta) {
        popUpTo(this@navToView.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}


@Composable
fun NavController(
    navController: NavHostController,
    modifier : Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Views.HOME.route,
        modifier = modifier
    ) {
        composable(Views.HOME.route) {
            HomeView(
                gotoNewEvent = {navController.navigate("newEvent")}
            )
        }
        composable(Views.CALENDAR.route) {
        }
        composable(Views.TASKS.route) {
            TasksView(
                onNavigateToEdit = { taskId ->
                    navController.navigate("editTask/$taskId")
                }
            )
        }
        composable(
            "editTask/{taskId}",
            arguments = listOf(navArgument("taskId") { type = NavType.StringType })
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.read {getStringOrNull("taskId")}.orEmpty()
            EditTaskView(
                taskId = taskId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable("newEvent"){
            CreateEventView(onNavigateBack = { navController.popBackStack() })
        }
        composable(Views.PROJECTS.route) {
        }
        composable(Views.JOURNAL.route) {
        }
    }
}