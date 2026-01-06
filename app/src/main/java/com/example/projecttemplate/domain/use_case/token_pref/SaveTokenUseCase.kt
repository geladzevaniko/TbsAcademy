package com.example.projecttemplate.domain.use_case.token_pref

import com.example.projecttemplate.domain.repository.usertoken.TokenPrefRepository
import javax.inject.Inject

class SaveTokenUseCase @Inject constructor(
    private val repository: TokenPrefRepository
) {
    suspend operator fun invoke(token: String){
        repository.saveToken(token)
    }
}