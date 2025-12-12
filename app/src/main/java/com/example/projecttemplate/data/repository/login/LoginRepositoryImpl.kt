package com.example.projecttemplate.data.repository.login

import com.example.projecttemplate.data.common.HandleResponse
import com.example.projecttemplate.data.common.asResource
import com.example.projecttemplate.data.mapper.login.toData
import com.example.projecttemplate.data.mapper.login.toDomain
import com.example.projecttemplate.data.remote.service.login.LoginService
import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.login.LoginResponseDomain
import com.example.projecttemplate.domain.model.login.LoginUser
import com.example.projecttemplate.domain.repository.login.LoginRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoginRepositoryImpl @Inject constructor(
    private val service: LoginService,
    private val handleResponse: HandleResponse
) : LoginRepository{

    override fun login(user: LoginUser): Flow<Resource<LoginResponseDomain>> {
        return handleResponse.safeApiCall {
            service.login(user.toData())
        }.asResource {
            it.toDomain()
        }
    }

}