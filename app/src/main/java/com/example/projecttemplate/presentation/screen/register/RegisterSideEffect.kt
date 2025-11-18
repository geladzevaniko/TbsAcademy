package com.example.projecttemplate.presentation.screen.register

import com.example.projecttemplate.presentation.base_side_effect.BaseSideEffect

interface RegisterSideEffect : BaseSideEffect {
    data object NavigateToLogin: RegisterSideEffect
}