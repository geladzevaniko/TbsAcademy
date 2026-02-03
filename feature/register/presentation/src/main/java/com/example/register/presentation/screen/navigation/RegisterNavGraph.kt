package com.example.register.presentation.screen.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.register.presentation.screen.register.RegisterScreen
import kotlinx.serialization.Serializable

@Serializable
data object RegisterRoute

fun NavGraphBuilder.registerNavGraph (){
    composable<RegisterRoute>{
        RegisterScreen()
    }
}