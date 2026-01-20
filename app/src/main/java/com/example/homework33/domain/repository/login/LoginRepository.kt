package com.example.homework33.domain.repository.login

import com.example.homework33.domain.common.Resource
import com.example.homework33.domain.model.login.LoginResponse
import kotlinx.coroutines.flow.Flow

interface LoginRepository {
    suspend fun login(
        email: String,
        password: String
    ) : Flow<Resource<LoginResponse>>
}