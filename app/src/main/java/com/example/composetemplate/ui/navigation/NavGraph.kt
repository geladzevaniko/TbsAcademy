package com.example.composetemplate.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.composetemplate.ui.screen.home.navigation.HomeRoute
import com.example.composetemplate.ui.screen.home.navigation.homeNavGraph


@Composable
fun NavGraph(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = HomeRoute
    ){
        homeNavGraph()
    }
}