package com.example.composetemplate.ui.screen.mapper.chat

import com.example.composetemplate.domain.model.Chat
import com.example.composetemplate.ui.screen.model.ChatModel

fun Chat.toPresentation() =
    ChatModel(
        id = id,
        image = image,
        owner = owner,
        lastMessage = lastMessage,
        lastActive = lastActive,
        unreadMessages = unreadMessages,
        isTyping = isTyping,
        lastMessageType = lastMessageType
    )

fun List<Chat>.toPresentation(): List<ChatModel> {
    return this.map { it.toPresentation() }
}