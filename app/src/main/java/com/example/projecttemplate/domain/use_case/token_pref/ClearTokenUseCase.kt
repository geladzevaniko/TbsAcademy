package com.example.projecttemplate.domain.use_case.token_pref

import com.example.projecttemplate.domain.repository.usertoken.TokenPrefRepository
import javax.inject.Inject

class ClearTokenUseCase @Inject constructor(
    private val repository: TokenPrefRepository
) {
    suspend operator fun invoke() {
        return repository.clearToken()
    }
}