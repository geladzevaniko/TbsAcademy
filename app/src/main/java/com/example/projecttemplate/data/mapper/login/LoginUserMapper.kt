package com.example.projecttemplate.data.mapper.login

import com.example.projecttemplate.data.remote.model.login.LoginDto
import com.example.projecttemplate.domain.model.login.LoginUser

fun LoginUser.toData() = LoginDto(
    email = email,
    password = password,
)