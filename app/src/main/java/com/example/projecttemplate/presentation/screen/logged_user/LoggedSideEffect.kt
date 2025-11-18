package com.example.projecttemplate.presentation.screen.logged_user

import com.example.projecttemplate.presentation.base_side_effect.BaseSideEffect

interface LoggedSideEffect : BaseSideEffect {
    data object NavigateToWelcome: LoggedSideEffect
}