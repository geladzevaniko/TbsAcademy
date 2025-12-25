package com.example.projecttemplate.data.remote.mapper.register

import com.example.projecttemplate.data.remote.dto.register.RegisterDto
import com.example.projecttemplate.domain.model.register.RegisterUser


fun RegisterUser.toData() = RegisterDto(
    email = email,
    password = password,
    userName = firstName.plus("1").plus(lastName),
    phoneNumber = phoneNumber,
    oneTimePassword = oneTimePassword,
    department = department
)