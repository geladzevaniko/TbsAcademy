package com.example.projecttemplate.presentation.screen.login

import com.example.projecttemplate.presentation.base_side_effect.BaseSideEffect

interface LoginSideEffect : BaseSideEffect {
    data object NavigateToHome: LoginSideEffect
}