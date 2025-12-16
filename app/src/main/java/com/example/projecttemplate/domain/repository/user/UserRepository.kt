package com.example.projecttemplate.domain.repository.user

import com.example.projecttemplate.domain.model.login.LoginUserDomain

interface UserRepository {
    fun getCurrentUser(): LoginUserDomain?
}