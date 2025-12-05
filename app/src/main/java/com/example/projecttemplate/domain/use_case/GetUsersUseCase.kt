package com.example.projecttemplate.domain.use_case

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.GetUsers
import com.example.projecttemplate.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val repository: UserRepository
) {
    operator fun invoke(): Flow<Resource<List<GetUsers>>> {
        return repository.getUsers()
    }
}