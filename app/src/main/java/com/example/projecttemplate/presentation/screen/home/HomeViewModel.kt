package com.example.projecttemplate.presentation.screen.home

import android.util.Log
import com.example.projecttemplate.data.local.image.ImageCompressor
import com.example.projecttemplate.domain.usecase.UploadImgUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val uploadImgUseCase: UploadImgUseCase,
    private val compressor: ImageCompressor
) : BaseViewModel<HomeState, HomeEvent, HomeSideEffect>(HomeState()){

    override fun onEvent(event: HomeEvent) {
        when(event){
            is HomeEvent.UploadImg -> uploadImg(event.imageUri)
        }
    }

    private fun uploadImg(imgUri: String){
        handleResponse(
            apiCall = { uploadImgUseCase(imgUri) },
            onSuccess = { Log.d("SUCCESS", it)},
            onError = { updateState { copy(error = it) }},
            onLoading = { updateState { copy(loader = it.isLoading) }}
        )
    }
}