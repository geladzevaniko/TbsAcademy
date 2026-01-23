package com.example.composetemplate.data.repository

import com.example.composetemplate.data.remote.common.HandleResponse
import com.example.composetemplate.data.remote.common.asResource
import com.example.composetemplate.data.remote.mapper.chat.toDomain
import com.example.composetemplate.data.remote.service.chat.ChatService
import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.Chat
import com.example.composetemplate.domain.repository.ChatRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ChatRepositoryImpl @Inject constructor(
    private val service: ChatService,
    private val handleResponse: HandleResponse
) : ChatRepository{
    override suspend fun fetchChat(): Flow<Resource<List<Chat>>> {
        return handleResponse.safeApiCall {
            service.fetchChat()
        }.asResource { it.toDomain() }
    }

}