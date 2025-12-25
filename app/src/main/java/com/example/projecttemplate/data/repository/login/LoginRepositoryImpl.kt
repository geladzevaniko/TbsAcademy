package com.example.projecttemplate.data.repository.login

import com.example.projecttemplate.data.remote.common.HandleResponse
import com.example.projecttemplate.data.remote.common.asResource
import com.example.projecttemplate.data.remote.mapper.login.toData
import com.example.projecttemplate.data.remote.mapper.login.toDomain
import com.example.projecttemplate.data.remote.service.login.LoginService
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.login.LoginResponse
import com.example.projecttemplate.domain.model.login.LoginUser
import com.example.projecttemplate.domain.repository.login.LoginRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoginRepositoryImpl @Inject constructor(
    private val service: LoginService,
    private val handleResponse: HandleResponse
) : LoginRepository{

    override fun login(loginUser: LoginUser): Flow<Resource<LoginResponse>> {
       return handleResponse.safeApiCall {
            service.login(loginUser.toData())
        }.asResource { it.toDomain() }
    }

}