package com.example.projecttemplate.domain.repository

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.GetUsers
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUsers() : Flow<Resource<List<GetUsers>>>

    suspend fun deleteUsers()
}