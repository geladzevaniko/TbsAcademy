package com.example.projecttemplate.data.remote.service

import com.example.projecttemplate.data.remote.model.PlaceDto
import retrofit2.Response
import retrofit2.http.GET

interface PlaceService{
    @GET("d7c6d734-6080-4045-a196-7da16339b6d7")
    suspend fun getPlaces(): Response<List<PlaceDto>>
}