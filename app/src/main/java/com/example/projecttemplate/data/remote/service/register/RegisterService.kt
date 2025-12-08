package com.example.projecttemplate.data.remote.service.register

import com.example.projecttemplate.data.remote.model.register.RegisterDto
import com.example.projecttemplate.data.remote.model.register.RegisterResponseDto
import retrofit2.http.Body
import retrofit2.http.POST

interface RegisterService {
    @POST("auth/v1/signup")
    suspend fun register(@Body body: RegisterDto): retrofit2.Response<RegisterResponseDto>
}