package com.example.projecttemplate.data.repository

import com.example.projecttemplate.data.common.Resource
import com.example.projecttemplate.data.common.safeApiCall
import com.example.projecttemplate.data.remote.auth.models.AuthDto
import com.example.projecttemplate.data.remote.auth.models.ResponseAuthDto
import com.example.projecttemplate.data.remote.auth.network.RegisterService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.Flow


class RegisterRepository(private val api: RegisterService) {

      fun register(email: String, password: String) : Flow<Resource<ResponseAuthDto>> = flow {
         val result: Resource<ResponseAuthDto> = safeApiCall {
             api.register(AuthDto(email, password))
         }
         emit(result)
     }.flowOn(Dispatchers.IO)

}