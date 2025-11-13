package com.example.projecttemplate.data.remote.auth.network

import com.example.projecttemplate.data.remote.auth.models.ResponseAuthDto
import com.example.projecttemplate.data.remote.auth.models.AuthDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthService {

    @POST("api/register")
    suspend fun register(@Body body: AuthDto): Response<ResponseAuthDto>

    @POST("api/login")
    suspend fun login(@Body body: AuthDto): Response<ResponseAuthDto>
}