package com.example.projecttemplate.domain.repository.register

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.register.RegisterResponse
import com.example.projecttemplate.domain.model.register.RegisterUser
import kotlinx.coroutines.flow.Flow

interface RegisterRepository {
    suspend fun register(registerUser: RegisterUser) : Flow<Resource<RegisterResponse>>
}