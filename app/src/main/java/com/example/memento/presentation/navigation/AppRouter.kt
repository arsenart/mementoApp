package com.example.memento.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.memento.R
import com.example.memento.presentation.screens.Dashboard
import com.example.memento.presentation.screens.Detail
import com.example.memento.presentation.screens.NoteCreate
import com.example.memento.presentation.screens.Schedule
import com.example.memento.presentation.screens.Settings

@Composable
fun AppRouter() {
    val navController = rememberNavController()
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

    val bottomItems = listOf(
        BottomNavigationItem(Routes.Schedule.route, "schedule", R.drawable.shedule, "Schedule"),
        BottomNavigationItem(Routes.Dashboard.route, "today", R.drawable.dashboard, "Dashboard"),

        BottomNavigationItem(Routes.Settings.route, "settings", R.drawable.settings, "Settings")
    )

    Scaffold(
        bottomBar = {
            MainBottomNavigation(
                navigationItems = bottomItems,
                currentRoute = currentRoute,
                onItemClick = { route ->
                    navController.navigate(route) {
                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Routes.Dashboard.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(Routes.Dashboard.route) { Dashboard(bottomItems,navController) }
            composable(Routes.Schedule.route) { Schedule(bottomItems,navController) }
            composable(Routes.NoteEditor.route) { NoteCreate(bottomItems,navController) }
            composable(
                route = Routes.Detail.route,
                arguments = listOf(navArgument("taskId") { type = NavType.IntType })
            ) { backStackEntry ->
                val taskId = backStackEntry.arguments?.getInt("taskId") ?: 0
                Detail(bottomItems,navController = navController, taskId = taskId)
            }

            composable(Routes.Settings.route) { Settings(bottomItems,navController) }
        }
    }
}

@Composable
fun MainBottomNavigation(
    navigationItems: List<BottomNavigationItem>,
    currentRoute: String?,
    onItemClick: (String) -> Unit
) {
    NavigationBar {
        navigationItems.forEach { item ->
            NavigationBarItem(
                icon = { Icon(painterResource(id = item.iconId), contentDescription = item.description) },
                selected = item.route == currentRoute,
                onClick = { onItemClick(item.route) },
                label = { Text(item.label) }
            )
        }
    }
}