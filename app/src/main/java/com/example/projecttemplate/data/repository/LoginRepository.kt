package com.example.projecttemplate.data.repository

import android.content.Context
import com.example.projecttemplate.data.common.Resource
import com.example.projecttemplate.data.common.safeApiCall
import com.example.projecttemplate.data.remote.auth.models.AuthDto
import com.example.projecttemplate.data.remote.auth.models.ResponseAuthDto
import com.example.projecttemplate.data.remote.auth.network.HttpClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class LoginRepository(context: Context) {

    val repository = SessionRepository(context)

    fun login(email: String, password: String, rememberMe: Boolean): Flow<Resource<ResponseAuthDto>> = flow {
        val result: Resource<ResponseAuthDto> = safeApiCall {
            HttpClient.loginApi.login(AuthDto(email, password))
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
    }.flowOn(Dispatchers.IO)
}
