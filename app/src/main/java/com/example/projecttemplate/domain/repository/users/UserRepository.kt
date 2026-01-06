package com.example.projecttemplate.domain.repository.users

import androidx.paging.PagingData
import com.example.projecttemplate.domain.model.users.GetUsers
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUsers(): Flow<PagingData<GetUsers>>
}