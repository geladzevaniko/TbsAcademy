package com.example.composetemplate.ui.screen

import android.util.Log
import com.example.composetemplate.domain.usecase.FetchChatUseCase
import com.example.composetemplate.ui.common.BaseViewModel
import com.example.composetemplate.ui.screen.mapper.chat.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val fetchChatUseCase: FetchChatUseCase
) : BaseViewModel<HomeState, Unit, Unit>(HomeState()){

    init {
        fetchChat()
    }

    private fun fetchChat(){
        handleResponse(
            apiCall = { fetchChatUseCase() },
            onSuccess = { updateState { copy(chatList = it.toPresentation()) } },
            onError = { Log.d("CHAT_ERROR", it) },
            onLoading = { }
        )
    }
}