package com.example.homework33.data.remote.mapper.register

import com.example.homework33.domain.model.register.RegisterResponse
import com.google.firebase.auth.AuthResult

fun AuthResult.toDomain() =
    RegisterResponse(
        uid = user?.uid.orEmpty(),
        email = user?.email.orEmpty(),
    )