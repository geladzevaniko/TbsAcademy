package com.example.projecttemplate.presentation

import android.util.Log
import com.example.projecttemplate.domain.use_case.pushnotification.GetFcmTokenUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val getFcmTokenUseCase: GetFcmTokenUseCase
) : BaseViewModel<Unit, Unit, Unit>(Unit){

    init {
        fetchFcmToken()
    }

    private fun fetchFcmToken(){
        handleResponse(
            apiCall = { getFcmTokenUseCase() },
            onSuccess = { Log.d("FetchingFCM", it) },
            onError = { println(it) },
            onLoading = { println(it)},
        )
    }
}