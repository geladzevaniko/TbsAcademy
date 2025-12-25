package com.example.projecttemplate.data.remote.service.event

import com.example.projecttemplate.data.remote.dto.event.EventsResponseDto
import retrofit2.Response
import retrofit2.http.GET

interface EventService {

    @GET("api/events")
    suspend fun getEvents(): Response<EventsResponseDto>
}
