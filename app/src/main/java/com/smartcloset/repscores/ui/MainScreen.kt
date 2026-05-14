package com.smartcloset.repscores.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.smartcloset.repscores.data.model.Workout
import com.smartcloset.repscores.ui.home.HomeScreen
import com.smartcloset.repscores.ui.navigation.Screen
import com.smartcloset.repscores.ui.profile.ProfileScreen
import com.smartcloset.repscores.ui.progress.ProgressScreen
import com.smartcloset.repscores.ui.settings.SettingsScreen
import com.smartcloset.repscores.ui.theme.DarkBackground
import com.smartcloset.repscores.ui.theme.NeonBlue

@Composable
fun MainScreen(
    onLogout: () -> Unit,
    onStartWorkout: (List<Workout>) -> Unit
) {
    val navController = rememberNavController()
    val items = listOf(
        BottomNavItem("Home", Screen.Home.route, Icons.Default.Home),
        BottomNavItem("Progress", Screen.Progress.route, Icons.Default.Star),
        BottomNavItem("Profile", Screen.Profile.route, Icons.Default.Person),
        BottomNavItem("Settings", Screen.Settings.route, Icons.Default.Settings),
    )

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = DarkBackground,
                contentColor = NeonBlue
            ) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                items.forEach { item ->
                    NavigationBarItem(
                        icon = { Icon(item.icon, contentDescription = item.title) },
                        label = { Text(item.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = NeonBlue,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                            indicatorColor = NeonBlue.copy(alpha = 0.1f)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) { 
                HomeScreen(onStartWorkout = onStartWorkout) 
            }
            composable(Screen.Progress.route) { ProgressScreen() }
            composable(Screen.Profile.route) { 
                ProfileScreen(onLogout = onLogout) 
            }
            composable(Screen.Settings.route) { 
                SettingsScreen(onLogout = onLogout) 
            }
        }
    }
}

data class BottomNavItem(
    val title: String,
    val route: String,
    val icon: ImageVector
)
