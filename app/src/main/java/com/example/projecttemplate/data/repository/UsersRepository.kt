package com.example.projecttemplate.data.repository
import com.example.projecttemplate.data.remote.users.models.UsersDto
import com.example.projecttemplate.data.remote.users.service.UsersService

import javax.inject.Inject

class UsersRepository @Inject constructor(
    private val api: UsersService, ){

    suspend fun getUsers(): List<UsersDto>{
        val response = api.getUsers()
        return response.data
    }

}