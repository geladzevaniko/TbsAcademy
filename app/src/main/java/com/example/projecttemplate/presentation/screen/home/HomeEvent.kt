package com.example.projecttemplate.presentation.screen.home

import com.example.projecttemplate.presentation.screen.home.model.CategoryModel


sealed class HomeEvent {
    data class OnSearchChange (val query: String) : HomeEvent()
    data class OnCategoryClick(val category: CategoryModel) : HomeEvent()
}