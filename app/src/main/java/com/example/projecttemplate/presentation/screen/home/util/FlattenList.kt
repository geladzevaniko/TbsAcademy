package com.example.projecttemplate.presentation.screen.home.util

import com.example.projecttemplate.presentation.screen.home.model.CategoryModel


fun flattenList(list: List<CategoryModel>) : List<CategoryModel>{
    val result = mutableListOf<CategoryModel>()

    fun flattenCategories(list: List<CategoryModel>){
        for (item in list){
            result.add(item)
            if (item.isExpanded){
                flattenCategories(item.children)
            }
        }
    }
    flattenCategories(list)
    return result

}