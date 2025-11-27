package com.example.projecttemplate.presentation.screen.add_user

import com.example.projecttemplate.UsersPrefs
import com.example.projecttemplate.presentation.models.LocalUserItem

sealed class AddUserEvent {
    data class SaveUser(val userData: LocalUserItem) : AddUserEvent()
    data class ReadUserData(val userData: UsersPrefs) : AddUserEvent()
}