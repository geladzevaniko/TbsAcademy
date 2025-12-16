package com.example.projecttemplate.domain.use_case.user

import com.example.projecttemplate.domain.model.login.LoginUserDomain
import com.example.projecttemplate.domain.repository.user.UserRepository
import javax.inject.Inject

class GetCurrentUserUseCase @Inject constructor(
    private val repository: UserRepository
) {
    operator fun invoke() : LoginUserDomain? {
        return repository.getCurrentUser()
    }
}