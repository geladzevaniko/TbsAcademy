package com.example.projecttemplate.data.remote.users.service

import com.example.projecttemplate.data.remote.users.models.ResponseUsersDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface UsersService {
    @GET("users")
    suspend fun getUsers(
        @Query("page") page: Int,
        @Query("per_page") perPage: Int = 6
    ): Response<ResponseUsersDto>
}