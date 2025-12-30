package com.example.projecttemplate.presentation.screen.home.model


data class CategoryModel(
    val id: String,
    val name: String,
    val children: List<CategoryModel>,
    val depth: Int,
    val hasChildren: Boolean,
    var isExpanded: Boolean
)
