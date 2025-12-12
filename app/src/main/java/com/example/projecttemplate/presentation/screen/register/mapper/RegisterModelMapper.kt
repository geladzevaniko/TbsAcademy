package com.example.projecttemplate.presentation.screen.register.mapper

import com.example.projecttemplate.domain.model.register.RegisterUser
import com.example.projecttemplate.presentation.screen.register.model.RegisterModel


fun RegisterModel.toDomain() = RegisterUser(
    email = email,
    password = password,
    userName = userName,
    repeatPassword = repeatPassword
)