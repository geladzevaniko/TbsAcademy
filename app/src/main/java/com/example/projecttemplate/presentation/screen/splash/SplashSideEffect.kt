package com.example.projecttemplate.presentation.screen.splash

import com.example.projecttemplate.presentation.base_side_effect.BaseSideEffect

sealed interface SplashSideEffect : BaseSideEffect{
    data object NavigateToHome: SplashSideEffect
    data object NavigateToWelcome: SplashSideEffect
}