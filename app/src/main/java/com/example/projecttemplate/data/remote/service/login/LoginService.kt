package com.example.projecttemplate.data.remote.service.login

import com.example.projecttemplate.data.remote.model.login.LoginDto
import com.example.projecttemplate.data.remote.model.login.LoginResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST


interface LoginService {
    @POST("auth/v1/token?grant_type=password")
    suspend fun login(@Body body: LoginDto) : Response<LoginResponseDto>
}