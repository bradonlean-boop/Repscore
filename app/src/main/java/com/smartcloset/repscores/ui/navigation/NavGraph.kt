package com.smartcloset.repscores.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.smartcloset.repscores.data.model.Workout
import com.smartcloset.repscores.ui.MainScreen
import com.smartcloset.repscores.ui.auth.AuthViewModel
import com.smartcloset.repscores.ui.auth.ForgotPasswordScreen
import com.smartcloset.repscores.ui.auth.LoginScreen
import com.smartcloset.repscores.ui.auth.RegisterScreen
import com.smartcloset.repscores.ui.theme.DarkBackground
import com.smartcloset.repscores.ui.theme.NeonBlue
import com.smartcloset.repscores.ui.workout.WorkoutSessionScreen

@Composable
fun SetupNavGraph(
    navController: NavHostController,
    authViewModel: AuthViewModel = hiltViewModel()
) {
    var activeWorkouts by remember { mutableStateOf<List<Workout>>(emptyList()) }
    val currentUser by authViewModel.currentUser.collectAsState()
    
    // Determine start destination based on auth state
    // We use a loading state while currentUser is being determined (if it starts as null and might change)
    // Actually, Firebase's currentUser is available immediately if cached.
    
    var isCheckingAuth by remember { mutableStateOf(true) }
    
    LaunchedEffect(currentUser) {
        // Simple delay to prevent flicker if needed, or just set it
        isCheckingAuth = false
    }

    if (isCheckingAuth) {
        Box(modifier = Modifier.fillMaxSize().background(DarkBackground), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = NeonBlue)
        }
    } else {
        val startDestination = if (currentUser != null) Screen.Main.route else Screen.Login.route

        NavHost(
            navController = navController,
            startDestination = startDestination
        ) {
            composable(route = Screen.Login.route) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(Screen.Main.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    onNavigateToRegister = { navController.navigate(Screen.Register.route) },
                    onNavigateToForgotPassword = { navController.navigate(Screen.ForgotPassword.route) }
                )
            }
            composable(route = Screen.Register.route) {
                RegisterScreen(
                    onRegisterSuccess = {
                        navController.navigate(Screen.Main.route) {
                            popUpTo(Screen.Register.route) { inclusive = true }
                        }
                    },
                    onNavigateToLogin = { navController.popBackStack() }
                )
            }
            composable(route = Screen.Main.route) {
                MainScreen(
                    onLogout = {
                        authViewModel.logout()
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Main.route) { inclusive = true }
                        }
                    },
                    onStartWorkout = { workouts ->
                        activeWorkouts = workouts
                        navController.navigate(Screen.Workout.route)
                    }
                )
            }
            composable(route = Screen.Workout.route) {
                WorkoutSessionScreen(
                    workouts = activeWorkouts,
                    onFinish = {
                        navController.popBackStack()
                    }
                )
            }
            composable(route = Screen.ForgotPassword.route) {
                ForgotPasswordScreen(
                    onBackToLogin = { navController.popBackStack() }
                )
            }
        }
    }
}
