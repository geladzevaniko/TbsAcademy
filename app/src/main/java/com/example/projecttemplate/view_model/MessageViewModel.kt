package com.example.projecttemplate.view_model

import androidx.lifecycle.ViewModel
import com.example.projecttemplate.models.MessageItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class MessageViewModel : ViewModel() {
    private val _messagesList = MutableStateFlow<List<MessageItem>>(emptyList())
    val messagesList = _messagesList.asStateFlow()


    fun addMessageInList(message: String, size: Int){
        val currentList = _messagesList.value
        val newMessage = MessageItem(messageText = message, size = size)
        _messagesList.value = currentList + newMessage
    }
}