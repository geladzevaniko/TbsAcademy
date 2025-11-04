package com.example.projecttemplate.models

import org.threeten.bp.LocalDateTime
import org.threeten.bp.ZoneId

data class MessageItem(
    val id: Long = System.currentTimeMillis(),
//    val sentTime: LocalDateTime = LocalDateTime.now(ZoneId.systemDefault()),
    val messageText: String,
    val size: Int,
)