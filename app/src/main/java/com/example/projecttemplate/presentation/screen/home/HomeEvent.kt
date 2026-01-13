package com.example.projecttemplate.presentation.screen.home

sealed class HomeEvent {
    data class UploadImg(val imageUri: String) : HomeEvent()
}