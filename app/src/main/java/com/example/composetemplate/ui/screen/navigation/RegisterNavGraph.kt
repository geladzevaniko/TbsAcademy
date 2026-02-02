package com.example.composetemplate.ui.screen.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.composetemplate.ui.screen.register.RegisterScreen
import kotlinx.serialization.Serializable

@Serializable
data object RegisterRoute

fun NavGraphBuilder.registerNavGraph (){
    composable<RegisterRoute>{
        RegisterScreen()
    }
}