package com.example.homework33.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homework33.ui.navigation.Destinations.LOGIN
import com.example.homework33.ui.navigation.Destinations.REGISTER
import com.example.homework33.ui.navigation.Destinations.REGISTER_USERNAME
import com.example.homework33.ui.navigation.Destinations.WELCOME
import com.example.homework33.ui.screen.login.LoginScreen
import com.example.homework33.ui.screen.register.RegisterScreen
import com.example.homework33.ui.screen.register_username.RegisterUserNameScreen
import com.example.homework33.ui.screen.welcome.WelcomeScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {
        composable(WELCOME) { WelcomeScreen(navController) }
        composable(REGISTER) { RegisterScreen(navController) }
        composable(REGISTER_USERNAME) { RegisterUserNameScreen(navController) }
        composable(LOGIN) { LoginScreen(navController) }
    }
}
