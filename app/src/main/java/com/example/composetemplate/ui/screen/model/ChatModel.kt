package com.example.composetemplate.ui.screen.model

data class ChatModel (
    val id: Int,
    val image: String? = null,
    val owner: String,
    val lastMessage: String,
    val lastActive: String,
    val unreadMessages: Int,
    val isTyping: Boolean,
    val lastMessageType: String
)