package com.example.composetemplate.data.remote.service

import com.example.composetemplate.data.remote.EndpointConstant.FIELD_ENDPOINT
import com.example.composetemplate.data.remote.dto.FieldDto
import retrofit2.Response
import retrofit2.http.GET

interface FieldService{
    @GET(FIELD_ENDPOINT)
    suspend fun fetchField() : Response<List<List<FieldDto>>>
}