package com.example.composetemplate.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.register.presentation.screen.navigation.RegisterRoute
import com.example.register.presentation.screen.navigation.registerNavGraph

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = RegisterRoute
    ){
        registerNavGraph()
    }
}