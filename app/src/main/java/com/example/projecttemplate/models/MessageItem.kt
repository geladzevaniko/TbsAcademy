package com.example.projecttemplate.models

data class MessageItem(
    val id: Long = System.currentTimeMillis(),
    val messageText: String
)