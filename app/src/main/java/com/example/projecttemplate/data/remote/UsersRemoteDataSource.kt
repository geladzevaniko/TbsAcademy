package com.example.projecttemplate.data.remote

import com.example.projecttemplate.data.remote.model.UsersDto

interface UsersRemoteDataSource {
    suspend fun getUsers(): List<UsersDto>
}