package com.example.projecttemplate.data.remote.service.register

import com.example.projecttemplate.data.remote.dto.register.PreregisterDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface PreregisterService {
    @POST("api/users-auth/preregister")
    suspend fun preregister(@Body body: PreregisterDto) : Response<Unit>
}