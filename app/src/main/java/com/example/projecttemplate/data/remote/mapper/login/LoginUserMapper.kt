package com.example.projecttemplate.data.remote.mapper.login

import com.example.projecttemplate.data.remote.dto.login.LoginDto
import com.example.projecttemplate.domain.model.login.LoginUser


fun LoginUser.toData() = LoginDto(
    email = email,
    password = password
)