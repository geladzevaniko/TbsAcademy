package com.example.projecttemplate.presentation.screen.logged_user

sealed class LoggedEvent {
    data object LogOut: LoggedEvent()
}