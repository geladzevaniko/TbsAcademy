package com.example.homework33.ui.screen.home.mapper.category

import com.example.homework33.domain.model.category.Category
import com.example.homework33.ui.screen.home.model.category.CategoryModel

fun Category.toPresentation() =
    CategoryModel(
        id = id,
        category = category
    )

fun List<Category>.toPresentation() : List<CategoryModel> = this.map { it.toPresentation() }