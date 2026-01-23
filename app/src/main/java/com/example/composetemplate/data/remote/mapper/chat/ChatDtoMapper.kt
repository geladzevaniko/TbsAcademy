package com.example.composetemplate.data.remote.mapper.chat

import com.example.composetemplate.data.remote.dto.ChatDto
import com.example.composetemplate.domain.model.Chat


fun ChatDto.toDomain() =
    Chat(
        id = id,
        image = image,
        owner = owner,
        lastMessage = lastMessage,
        lastActive = lastActive,
        unreadMessages = unreadMessages,
        isTyping = isTyping,
        lastMessageType = lastMessageType
    )
fun List<ChatDto>.toDomain(): List<Chat> {
    return this.map { it.toDomain() }
}