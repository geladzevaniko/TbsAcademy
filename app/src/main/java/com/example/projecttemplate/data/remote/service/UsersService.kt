package com.example.projecttemplate.data.remote.service

import com.example.projecttemplate.data.remote.model.UsersDto
import retrofit2.Response
import retrofit2.http.GET

interface UsersService {
    @GET("v1/3668d139-e182-4fe2-b909-6259524117cb")
    suspend fun getUsers(): Response<List<UsersDto>>
}