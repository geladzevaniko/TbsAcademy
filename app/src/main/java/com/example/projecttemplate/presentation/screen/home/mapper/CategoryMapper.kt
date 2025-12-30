package com.example.projecttemplate.presentation.screen.home.mapper

import com.example.projecttemplate.domain.model.Category
import com.example.projecttemplate.presentation.screen.home.model.CategoryModel

fun Category.toPresentation(depth: Int = 0): CategoryModel {
    return CategoryModel(
        id = id,
        name = name,
        children = children.map { it.toPresentation(depth + 1) },
        depth = depth,
        hasChildren = children.isNotEmpty(),
        isExpanded = true,
    )
}
