package com.example.homework33.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navOptions
import com.example.homework33.ui.screen.home.HomeScreen
import com.example.homework33.ui.screen.home.HomeState
import com.example.homework33.ui.screen.login.LoginScreen
import com.example.homework33.ui.screen.register.RegisterScreen
import com.example.homework33.ui.screen.welcome.WelcomeScreen
import kotlinx.serialization.Serializable

@Serializable
data object WelcomeRoute

@Serializable
data object LoginRoute

@Serializable
data object RegisterRoute

@Serializable
data object HomeRoute


@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController, startDestination = HomeRoute
    ) {
        composable<WelcomeRoute> {
            WelcomeScreen(
                onLoginClick = { navController.navigate(LoginRoute) },
                onRegisterClick = { navController.navigate(RegisterRoute) }
            )
        }

        composable<LoginRoute> {
            LoginScreen(
                onLoginClick = {
                    navController.navigate(
                        HomeRoute,
                        navOptions = navOptions {
                            popUpTo(WelcomeRoute){
                                inclusive = true
                            }
                        }
                    ) },

                onBackClick = { navController.popBackStack()}
            )
        }

        composable<RegisterRoute> {
            RegisterScreen(
                onRegisterClick = { navController.navigate(LoginRoute) },
                onBackClick = { navController.popBackStack()}
            )
        }

        composable<HomeRoute> { HomeScreen() }
    }
}
