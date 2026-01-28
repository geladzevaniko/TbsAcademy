package com.example.composetemplate.data.remote.service

import com.example.composetemplate.data.remote.dto.LocationDto
import com.example.composetemplate.data.remote.service.EndpointConst.LOCATION_ENDPOINT
import retrofit2.Response
import retrofit2.http.GET

interface LocationService {
    @GET(LOCATION_ENDPOINT)
    suspend fun fetchLocation(): Response<List<LocationDto>>
}