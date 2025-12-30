package com.example.projecttemplate.presentation.screen.home

import com.example.projecttemplate.presentation.screen.home.model.CategoryModel

data class HomeState (
    val loader: Boolean = false,
    val error: String? = null,
    val categoryList: List<CategoryModel> = emptyList(),
    val parentCategory: List<CategoryModel> = emptyList(),
)