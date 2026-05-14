package com.smartcloset.repscores.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Register : Screen("register")
    object ForgotPassword : Screen("forgot_password")
    object Main : Screen("main")
    object Home : Screen("home")
    object Progress : Screen("progress")
    object Workout : Screen("workout")
    object Profile : Screen("profile")
    object Settings : Screen("settings")
}
