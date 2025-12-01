package com.example.projecttemplate.data.remote.service.auth

import com.example.projecttemplate.data.remote.models.auth.AuthDto
import com.example.projecttemplate.data.remote.models.auth.ResponseAuthDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface RegisterService {
    @POST("register")
    suspend fun register(@Body body: AuthDto): Response<ResponseAuthDto>
}