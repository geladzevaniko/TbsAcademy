package com.example.projecttemplate.data.remote.auth.service

import com.example.projecttemplate.data.remote.auth.models.AuthDto
import com.example.projecttemplate.data.remote.auth.models.ResponseAuthDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface RegisterService {
    @POST("api/register")
    suspend fun register(@Body body: AuthDto): Response<ResponseAuthDto>
}