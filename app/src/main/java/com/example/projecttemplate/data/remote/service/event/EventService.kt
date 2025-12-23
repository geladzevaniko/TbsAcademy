package com.example.projecttemplate.data.remote.service.event

import com.example.projecttemplate.data.remote.dto.event.EventDto
import retrofit2.Response
import retrofit2.http.GET

interface EventService {

    @GET("events")
    suspend fun getEvents(): Response<List<EventDto>>
}
