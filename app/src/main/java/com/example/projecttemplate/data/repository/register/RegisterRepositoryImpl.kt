package com.example.projecttemplate.data.repository.register

import com.example.projecttemplate.data.common.HandleResponse
import com.example.projecttemplate.data.common.asResource
import com.example.projecttemplate.data.mapper.register.toData
import com.example.projecttemplate.data.mapper.register.toDomain
import com.example.projecttemplate.data.remote.service.register.RegisterService
import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.register.RegisterResponseDomain
import com.example.projecttemplate.domain.model.register.RegisterUser
import com.example.projecttemplate.domain.repository.register.RegisterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class RegisterRepositoryImpl @Inject constructor(
    private val service: RegisterService,
    private val handleResponse: HandleResponse
) : RegisterRepository{

    override fun register(user: RegisterUser): Flow<Resource<RegisterResponseDomain>> {
        return handleResponse.safeApiCall {
            service.register(user.toData())
        }.asResource {
            it.toDomain()
        }
    }
}