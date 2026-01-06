package com.example.projecttemplate.domain.use_case.user

import androidx.paging.PagingData
import com.example.projecttemplate.domain.model.users.GetUsers
import com.example.projecttemplate.domain.repository.users.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(private val repository: UserRepository) {
    operator fun invoke(): Flow<PagingData<GetUsers>> {
        return repository.getUsers()
    }
}