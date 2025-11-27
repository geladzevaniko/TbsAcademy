package com.example.projecttemplate.presentation.screen.add_user

import androidx.annotation.StringRes
import com.example.projecttemplate.presentation.base_side_effect.BaseSideEffect

sealed interface AddUserSideEffect : BaseSideEffect{
    data object NavigateToLocalProfile: AddUserSideEffect
    data class ShowError(@StringRes val messageRes: Int) : AddUserSideEffect
}