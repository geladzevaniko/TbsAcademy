package com.example.projecttemplate.data.repository.register

import com.example.projecttemplate.data.remote.common.HandleResponse
import com.example.projecttemplate.data.remote.common.asResource
import com.example.projecttemplate.data.remote.mapper.register.toData
import com.example.projecttemplate.data.remote.mapper.register.toDomain
import com.example.projecttemplate.data.remote.service.register.RegisterService
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.register.RegisterResponse
import com.example.projecttemplate.domain.model.register.RegisterUser
import com.example.projecttemplate.domain.repository.register.RegisterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RegisterRepositoryImpl @Inject constructor(
    private val service: RegisterService,
    private val handleResponse: HandleResponse
) : RegisterRepository{
    override suspend fun register(registerUser: RegisterUser): Flow<Resource<RegisterResponse>> {
        return handleResponse.safeApiCall {
            service.register(registerUser.toData())
        }.asResource { it.toDomain() }
    }
}