package com.example.projecttemplate.data.remote.service.post

import com.example.projecttemplate.data.remote.model.post.PostDto
import retrofit2.Response
import retrofit2.http.GET

interface PostService {
    @GET("1e3f40b1-19a5-4986-ad60-fdc80c27234b")
    suspend fun getPost(): Response<List<PostDto>>
}