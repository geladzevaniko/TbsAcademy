package com.example.register.data.remote.service

import com.example.core.data.remote.EndpointConstant.FIELD_ENDPOINT
import com.example.register.data.remote.dto.FieldDto
import retrofit2.Response
import retrofit2.http.GET

interface FieldService{
    @GET(FIELD_ENDPOINT)
    suspend fun fetchField() : Response<List<List<FieldDto>>>
}