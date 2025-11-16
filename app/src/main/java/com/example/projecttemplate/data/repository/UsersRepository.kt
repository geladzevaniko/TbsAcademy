package com.example.projecttemplate.data.repository

import com.example.projecttemplate.data.remote.users.models.UsersDto
import com.example.projecttemplate.data.remote.users.network.UsersService

class UsersRepository (private val api: UsersService){

    suspend fun getUsers(): List<UsersDto>{
        val response = api.getUsers()
        return response.data
    }
}