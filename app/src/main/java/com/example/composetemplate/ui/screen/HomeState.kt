package com.example.composetemplate.ui.screen

import com.example.composetemplate.ui.screen.model.ChatModel

data class HomeState (
    val isLoading: Boolean = false,
    val error: String? = null,
    val chatList: List<ChatModel> = emptyList(),
)