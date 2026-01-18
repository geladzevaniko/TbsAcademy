package com.example.homework33.ui.screen.home

sealed class HomeEvent {
    data object FetchProduct: HomeEvent()
    data object FetchCategory: HomeEvent()
}