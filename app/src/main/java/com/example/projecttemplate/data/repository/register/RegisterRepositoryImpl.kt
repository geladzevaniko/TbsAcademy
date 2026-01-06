package com.example.projecttemplate.data.repository.register

import com.example.projecttemplate.data.common.HandleResponse
import com.example.projecttemplate.data.common.asResource
import com.example.projecttemplate.data.mapper.toAuthDto
import com.example.projecttemplate.data.mapper.toDomain
import com.example.projecttemplate.data.remote.service.auth.RegisterService
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.auth.AuthResponseModel
import com.example.projecttemplate.domain.model.auth.RegisterUser
import com.example.projecttemplate.domain.repository.register.RegisterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RegisterRepositoryImpl @Inject constructor(
    private val api: RegisterService,
    private val handleResponse: HandleResponse
) : RegisterRepository {


    override fun register(registerModel: RegisterUser): Flow<Resource<AuthResponseModel>> {
        return handleResponse.safeApiCall {
            api.register(registerModel.toAuthDto())
        }.asResource { dto ->
            dto.toDomain()
        }
    }

}