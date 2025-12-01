package com.example.projecttemplate.presentation.screen.register.mapper

import com.example.projecttemplate.domain.model.auth.RegisterUser
import com.example.projecttemplate.presentation.screen.register.RegisterModel


fun RegisterUser.toPresentation() : RegisterModel{
    return RegisterModel(
        email = email,
        password = password,
        repeatPassword = repeatPassword
    )
}