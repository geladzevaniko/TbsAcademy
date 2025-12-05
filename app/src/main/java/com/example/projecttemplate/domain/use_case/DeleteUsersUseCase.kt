package com.example.projecttemplate.domain.use_case

import com.example.projecttemplate.domain.repository.UserRepository
import javax.inject.Inject

class DeleteUsersUseCase @Inject constructor(
    private val repository: UserRepository
) {
    suspend operator fun invoke() {
        repository.deleteUsers()
    }
}