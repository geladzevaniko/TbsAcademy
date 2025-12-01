package com.example.projecttemplate.presentation.screen.add_user

import com.example.projecttemplate.domain.model.local_user.LocalUser

sealed class AddUserEvent {
    data class SaveUser(val userData: LocalUser) : AddUserEvent()
    data class ReadUserData(val userData: LocalUser) : AddUserEvent()
}