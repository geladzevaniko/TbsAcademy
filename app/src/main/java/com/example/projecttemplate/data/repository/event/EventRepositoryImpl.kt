package com.example.projecttemplate.data.repository.event

import com.example.projecttemplate.data.remote.common.HandleResponse
import com.example.projecttemplate.data.remote.common.asResource
import com.example.projecttemplate.data.remote.mapper.event.toDomain
import com.example.projecttemplate.data.remote.service.event.EventService
import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.event.GetEvent
import com.example.projecttemplate.domain.repository.event.EventRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class EventRepositoryImpl @Inject constructor(
    private val service: EventService,
    private val handleResponse: HandleResponse
)  : EventRepository{
    override suspend fun getEvents(): Flow<Resource<List<GetEvent>>> {
        return handleResponse.safeApiCall { service.getEvents() }
            .asResource { dto ->
                dto.items.map { it.toDomain() }
            }
    }
}