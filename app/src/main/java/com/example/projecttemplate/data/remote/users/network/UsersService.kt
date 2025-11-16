package com.example.projecttemplate.data.remote.users.network

import com.example.projecttemplate.data.remote.users.models.ResponseUsersDto
import retrofit2.http.GET

interface UsersService {
    @GET("api/users?page=1")
    suspend fun getUsers(): ResponseUsersDto
}