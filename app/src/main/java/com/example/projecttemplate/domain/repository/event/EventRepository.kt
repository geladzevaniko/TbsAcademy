package com.example.projecttemplate.domain.repository.event

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.event.GetEvent
import kotlinx.coroutines.flow.Flow

interface EventRepository {
    suspend fun getEvents(): Flow<Resource<List<GetEvent>>>
}