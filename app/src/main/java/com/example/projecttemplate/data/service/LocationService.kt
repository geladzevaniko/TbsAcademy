package com.example.projecttemplate.data.service

import com.example.projecttemplate.data.model.LocationDto
import retrofit2.http.GET

interface LocationService {
    @GET("e3215354-6784-4bae-9bb9-25b39360971b")
    suspend fun getLocations(): List<LocationDto>
}