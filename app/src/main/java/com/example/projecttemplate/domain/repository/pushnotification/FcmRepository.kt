package com.example.projecttemplate.domain.repository.pushnotification

import com.example.projecttemplate.domain.common.Resource
import kotlinx.coroutines.flow.Flow

interface FcmRepository {
    suspend fun getFcmToken(): Flow<Resource<String>>
}