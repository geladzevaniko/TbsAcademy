package com.example.projecttemplate.domain.util

import com.example.projecttemplate.domain.model.Category

fun List<Category>.filterRecursive(query: String): List<Category> {
    return this.mapNotNull { category ->
        val filteredChildren = category.children.filterRecursive(query)
        if (category.name.contains(query, ignoreCase = true) || filteredChildren.isNotEmpty()) {
            category.copy(children = filteredChildren)
        } else null
    }
}
