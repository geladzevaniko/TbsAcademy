package com.example.composetemplate.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.composetemplate.ui.screen.navigation.RegisterRoute
import com.example.composetemplate.ui.screen.navigation.registerNavGraph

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