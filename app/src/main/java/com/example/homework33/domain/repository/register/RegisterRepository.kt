package com.example.homework33.domain.repository.register

import com.example.homework33.domain.common.Resource
import com.example.homework33.domain.model.register.RegisterResponse
import kotlinx.coroutines.flow.Flow

interface RegisterRepository {
    suspend fun login(
        email: String,
        password: String
    ) : Flow<Resource<RegisterResponse>>
}