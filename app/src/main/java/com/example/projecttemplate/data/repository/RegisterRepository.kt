package com.example.projecttemplate.data.repository

import com.example.projecttemplate.data.common.HandleResponse
import com.example.projecttemplate.data.common.Resource
import com.example.projecttemplate.data.remote.auth.models.AuthDto
import com.example.projecttemplate.data.remote.auth.models.ResponseAuthDto
import com.example.projecttemplate.data.remote.auth.service.RegisterService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class RegisterRepository @Inject constructor(
    private val api: RegisterService,
    private val handleResponse: HandleResponse
) {

    fun register(email: String, password: String): Flow<Resource<ResponseAuthDto>> = flow {
        emit(Resource.Loader(true))
        val result: Resource<ResponseAuthDto> = handleResponse.safeApiCall {
            api.register(AuthDto(email, password))
        }
        emit(result)
        emit(Resource.Loader(false))
    }.flowOn(Dispatchers.IO)

}