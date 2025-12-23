package com.example.projecttemplate.domain.use_case.event

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.event.GetEvent
import com.example.projecttemplate.domain.repository.event.EventRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetEventUseCase @Inject constructor(
    private val repository: EventRepository
) {
    suspend operator fun invoke() : Flow<Resource<List<GetEvent>>>{
        return repository.getEvents()
    }
}