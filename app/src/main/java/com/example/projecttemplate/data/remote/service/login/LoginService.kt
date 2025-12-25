package com.example.projecttemplate.data.remote.service.login

import com.example.projecttemplate.data.remote.dto.login.LoginDto
import com.example.projecttemplate.data.remote.dto.login.LoginResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST


interface LoginService {
    @POST("api/users-auth/authenticate")
    suspend fun login(@Body body: LoginDto) : Response<LoginResponseDto>
}