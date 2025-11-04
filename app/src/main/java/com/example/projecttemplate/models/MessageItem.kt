package com.example.projecttemplate.models

import java.time.LocalDateTime
import java.time.ZoneId


data class MessageItem(
    val id: Long = System.currentTimeMillis(),
    val sentTime: LocalDateTime = LocalDateTime.now(ZoneId.systemDefault()),
    val messageText: String,
    val size: Int,
)