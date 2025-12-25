package com.example.projecttemplate.presentation.screen.login.mapper

import com.example.projecttemplate.domain.model.login.LoginUser
import com.example.projecttemplate.presentation.screen.login.model.LoginModel


fun LoginModel.toDomain() = LoginUser(
    email = email,
    password = password
)