package com.example.projecttemplate.presentation.navigation

import com.example.projecttemplate.presentation.base_side_effect.BaseSideEffect

sealed interface NavigationEvent : BaseSideEffect{
    data object ToLogin : NavigationEvent
    data object ToHome : NavigationEvent
}