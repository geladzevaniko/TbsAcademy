package com.example.homework33.ui.screen.home

sealed class HomeEvent {
    data class FetchProduct(val category: String): HomeEvent()
    data object FetchCategory: HomeEvent()
}