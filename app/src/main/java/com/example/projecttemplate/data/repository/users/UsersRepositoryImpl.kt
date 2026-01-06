package com.example.projecttemplate.data.repository.users
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.example.projecttemplate.data.mapper.toDomain
import com.example.projecttemplate.data.remote.paging.UsersPagingSource
import com.example.projecttemplate.data.remote.service.users.UsersService
import com.example.projecttemplate.domain.model.users.GetUsers
import com.example.projecttemplate.domain.repository.users.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UsersRepositoryImpl @Inject constructor(
    private val api: UsersService
): UserRepository{

    override fun getUsers(): Flow<PagingData<GetUsers>>{
        return Pager(
            config = PagingConfig(
                pageSize = 6,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { UsersPagingSource(api)}
        ).flow.map { pagingData ->
            pagingData.map { it.toDomain() }
        }
    }
}