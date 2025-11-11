package com.example.projecttemplate.network

import com.example.projecttemplate.models.AuthResponse
import com.example.projecttemplate.models.UserItem
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthService {
    @POST("api/register")
    suspend fun register(@Body body: UserItem): Response<AuthResponse>

    @POST("api/login")
    suspend fun login(@Body body: UserItem): Response<AuthResponse>
}