package com.example.composetemplate.domain.repository

import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.Chat
import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    suspend fun fetchChat() : Flow<Resource<List<Chat>>>
}