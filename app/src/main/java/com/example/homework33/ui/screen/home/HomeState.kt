package com.example.homework33.ui.screen.home

import com.example.homework33.ui.screen.home.model.category.CategoryModel
import com.example.homework33.ui.screen.home.model.product.ProductModel

data class HomeState (
    val loader: Boolean = false,
    val error: String? = null,
    val productList: List<ProductModel> = emptyList(),
    val categoryList: List<CategoryModel> = emptyList(),
)