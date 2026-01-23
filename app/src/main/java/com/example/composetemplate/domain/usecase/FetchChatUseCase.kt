package com.example.composetemplate.domain.usecase

import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.Chat
import com.example.composetemplate.domain.repository.ChatRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FetchChatUseCase @Inject constructor(
    private val repository: ChatRepository
) {
    suspend operator fun invoke() : Flow<Resource<List<Chat>>> {
        return repository.fetchChat()
    }
}