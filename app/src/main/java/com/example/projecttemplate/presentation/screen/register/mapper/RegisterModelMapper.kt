package com.example.projecttemplate.presentation.screen.register.mapper

import com.example.projecttemplate.domain.model.register.RegisterUser
import com.example.projecttemplate.presentation.screen.register.model.RegisterModel


fun RegisterModel.toDomain() = RegisterUser(
    firstName = firstName,
    lastName = lastName,
    email = email,
    phoneNumber = phoneNumber,
    department = department,
    password = password,
    confirmPassword = confirmPassword,
    privacyPolicy = privacyPolicy,
    oneTimePassword = oneTimePassword,
)