package com.example.projecttemplate.presentation.screen.add_user

import androidx.annotation.StringRes

sealed interface AddUserSideEffect{
    data object NavigateToLocalProfile: AddUserSideEffect
    data class ShowError(@StringRes val messageRes: Int) : AddUserSideEffect
}