package com.example.projecttemplate.presentation.screen.home.mapper

import com.example.projecttemplate.domain.model.login.LoginUserDomain
import com.example.projecttemplate.presentation.screen.home.model.UserModel


fun LoginUserDomain.toPresentation() = UserModel(
    userId = id,
    firstName = fullName,
    email = email
)