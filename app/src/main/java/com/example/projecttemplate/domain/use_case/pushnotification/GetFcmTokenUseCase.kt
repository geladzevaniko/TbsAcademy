package com.example.projecttemplate.domain.use_case.pushnotification

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.repository.pushnotification.FcmRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetFcmTokenUseCase @Inject constructor(
    private val repository: FcmRepository
){
    suspend operator fun invoke() : Flow<Resource<String>> {
        return repository.getFcmToken()
    }
}