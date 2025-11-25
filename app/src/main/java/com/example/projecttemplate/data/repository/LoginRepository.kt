package com.example.projecttemplate.data.repository

import com.example.projecttemplate.data.common.HandleResponse
import com.example.projecttemplate.data.common.Resource
import com.example.projecttemplate.data.remote.auth.models.AuthDto
import com.example.projecttemplate.data.remote.auth.models.ResponseAuthDto
import com.example.projecttemplate.data.remote.auth.service.LoginService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class LoginRepository @Inject constructor(
    private val api: LoginService,
    private val handleResponse: HandleResponse,
    private val repository: SessionRepository
) {

    fun login(email: String, password: String, rememberMe: Boolean): Flow<Resource<ResponseAuthDto>> = flow {
        emit(Resource.Loader(true))
        val result: Resource<ResponseAuthDto> = handleResponse.safeApiCall {
            api.login(AuthDto(email, password))
        }
        if (result is Resource.Success){
            val token = result.data.token

            token?.let {
                if (rememberMe){
                    repository.saveToken(token)
                }
            }
            emit(result)
        }else if(result is Resource.Error){
            emit(result)
        }
        emit(Resource.Loader(false))
    }.flowOn(Dispatchers.IO)

}
