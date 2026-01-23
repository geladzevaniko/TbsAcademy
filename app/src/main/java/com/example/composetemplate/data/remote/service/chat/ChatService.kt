package com.example.composetemplate.data.remote.service.chat

import com.example.composetemplate.data.remote.dto.ChatDto
import com.example.composetemplate.data.remote.service.chat.EndpointConst.CHAT_ENDPOINT
import retrofit2.Response
import retrofit2.http.GET


interface ChatService{
    @GET(CHAT_ENDPOINT)
    suspend fun fetchChat() : Response<List<ChatDto>>
}