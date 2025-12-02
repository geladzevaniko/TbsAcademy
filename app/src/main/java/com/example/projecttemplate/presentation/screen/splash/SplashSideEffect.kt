package com.example.projecttemplate.presentation.screen.splash

sealed interface SplashSideEffect{
    data object NavigateToSecurity: SplashSideEffect
}