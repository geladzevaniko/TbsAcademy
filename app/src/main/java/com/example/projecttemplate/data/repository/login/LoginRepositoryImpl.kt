package com.example.projecttemplate.data.repository.login

import com.example.projecttemplate.data.common.HandleResponse
import com.example.projecttemplate.data.common.asResource
import com.example.projecttemplate.data.mapper.toAuthDto
import com.example.projecttemplate.data.mapper.toDomain
import com.example.projecttemplate.data.remote.service.auth.LoginService
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.auth.AuthResponseModel
import com.example.projecttemplate.domain.model.auth.LoginUser
import com.example.projecttemplate.domain.repository.login.LoginRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoginRepositoryImpl @Inject constructor(
    private val api: LoginService,
    private val handleResponse: HandleResponse,
) : LoginRepository {

    override fun login(loginModel: LoginUser): Flow<Resource<AuthResponseModel>> {
        return handleResponse.safeApiCall {
            api.login(loginModel.toAuthDto())
        }.asResource { dto ->
            dto.toDomain()
        }
    }
}