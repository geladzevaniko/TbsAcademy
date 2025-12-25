package com.example.projecttemplate.data.remote.service.register

import com.example.projecttemplate.data.remote.dto.register.RegisterDto
import com.example.projecttemplate.data.remote.dto.register.RegisterResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface RegisterService {
    @POST("api/users-auth/register")
    suspend fun register(@Body body: RegisterDto) : Response<RegisterResponseDto>
}