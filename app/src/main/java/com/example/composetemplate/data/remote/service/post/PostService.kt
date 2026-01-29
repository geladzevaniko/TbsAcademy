package com.example.composetemplate.data.remote.service.post

import com.example.composetemplate.data.remote.EndpointConst.POST_ENDPOINT
import com.example.composetemplate.data.remote.dto.post.PostDto
import retrofit2.Response
import retrofit2.http.GET

interface PostService {
    @GET(POST_ENDPOINT)
    suspend fun fetchPost(): Response<List<PostDto>>
}