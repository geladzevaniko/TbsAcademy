package com.example.composetemplate.domain.repository

import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.Location
import kotlinx.coroutines.flow.Flow

interface LocationRepository {
    suspend fun fetchLocation(): Flow<Resource<List<Location>>>
}