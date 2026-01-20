package com.example.homework33.data.remote.mapper.login

import com.example.homework33.domain.model.login.LoginResponse
import com.google.firebase.auth.AuthResult

fun AuthResult.toDomain() =
    LoginResponse(
        uid = user?.uid.orEmpty(),
        email = user?.email.orEmpty(),
    )