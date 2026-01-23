package com.example.composetemplate.domain.model



data class Chat(
    val id: Int,
    val image: String? = null,
    val owner: String,
    val lastMessage: String,
    val lastActive: String,
    val unreadMessages: Int,
    val isTyping: Boolean,
    val lastMessageType: String
)
