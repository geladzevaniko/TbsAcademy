package com.example.projecttemplate.data.remote.auth.network

import com.example.projecttemplate.data.remote.auth.models.AuthDto
import com.example.projecttemplate.data.remote.auth.models.ResponseAuthDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface LoginService {
    @POST("api/login")
    suspend fun login(@Body body: AuthDto): Response<ResponseAuthDto>
}