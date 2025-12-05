package com.example.projecttemplate.data.repostory

import com.example.projecttemplate.data.local.UsersLocalDataSource
import com.example.projecttemplate.data.remote.UsersRemoteDataSource
import com.example.projecttemplate.data.mapper.toDomain
import com.example.projecttemplate.data.mapper.toEntity
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.GetUsers
import com.example.projecttemplate.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UsersRepositoryImpl @Inject constructor(
    private val localDataSource: UsersLocalDataSource,
    private val remoteDataSource: UsersRemoteDataSource
) : UserRepository{

    override fun getUsers(): Flow<Resource<List<GetUsers>>> = flow{
        emit(Resource.Loader(true))

        try {
            val remoteUsers = remoteDataSource.getUsers()
            val userEntities = remoteUsers.map { it.toEntity() }
            localDataSource.insertUsers(userEntities)
        }catch (e: Exception){
            emit(Resource.Error(errorMessage = e.message ?: ""))
        }
        emit(Resource.Loader(false))

        localDataSource.getUsers().map { entities ->
            Resource.Success(entities.map { it.toDomain() })
        }.collect { emit(it) }
    }

    override suspend fun deleteUsers() {
        localDataSource.deleteAll()
    }
}