package com.example.projecttemplate.data.repostory

import com.example.projecttemplate.data.remote.UsersRemoteDataSource
import com.example.projecttemplate.data.remote.model.UsersDto
import com.example.projecttemplate.data.remote.service.UsersService
import javax.inject.Inject

class UsersRemoteDataSourceImpl  @Inject constructor(
    private val service: UsersService
) : UsersRemoteDataSource{
    override suspend fun getUsers(): List<UsersDto> {
        val response = service.getUsers()
        return if(response.isSuccessful){
            response.body() ?: emptyList()
        }else{
            throw Exception("${response.code()}")
        }
    }

}