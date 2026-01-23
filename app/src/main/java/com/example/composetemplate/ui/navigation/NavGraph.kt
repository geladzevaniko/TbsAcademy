package com.example.composetemplate.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.composetemplate.ui.screen.detail.DetailScreen
import com.example.composetemplate.ui.screen.home.HomeScreen
import kotlinx.serialization.Serializable

@Serializable
data object HomeRoute

@Serializable
data class DetailRoute(val orderId: Int)

@Composable
fun NavGraph(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = HomeRoute
    ){
        composable<HomeRoute> {
            HomeScreen(
                routeDetail = {orderId ->
                    navController.navigate(
                        DetailRoute(orderId = orderId)
                    )
                }
            )
        }

        composable<DetailRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<DetailRoute>()

            DetailScreen(
                routeHome = { navController.popBackStack() },
                orderId = route.orderId
            )
        }

    }
}