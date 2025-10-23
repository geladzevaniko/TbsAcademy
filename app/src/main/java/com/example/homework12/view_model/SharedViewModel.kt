package com.example.homework12.view_model

import androidx.lifecycle.ViewModel
import com.example.homework12.R
import com.example.homework12.models.CategoryItems
import com.example.homework12.models.ProductItems

class SharedViewModel : ViewModel() {

    lateinit var selectedBtn : String

    val itemsCategory = listOf<CategoryItems>(
        CategoryItems(
            btnTitle = "All",
            btnTag = "all"
        ),

        CategoryItems(
            btnTitle = "Party",
            btnTag = "party"
        ),

        CategoryItems(
            btnTitle = "Camping",
            btnTag = "camping"
        ),

        CategoryItems(
            btnTitle = "Category1",
            btnTag = "category1"
        ),

        CategoryItems(
            btnTitle = "Category2",
            btnTag = "category2"
        ),

        CategoryItems(
            btnTitle = "Category3",
            btnTag = "category3"
        )
    )

    val productItemsList = listOf<ProductItems>(
        ProductItems(
            id = System.currentTimeMillis(),
            image = R.mipmap.img_outfit_02,
            title = "Black jacket",
            price = 120,
            category = "camping"
        ),

        ProductItems(
            id = System.currentTimeMillis(),
            image = R.mipmap.img_outfit_03,
            title = "Yello shirt",
            price = 30,
            category = "party"
        ),

        ProductItems(
            id = System.currentTimeMillis(),
            image = R.mipmap.img_outfit_04,
            title = "Shirt and dress",
            price = 139,
            category = "category1"
        ),

        ProductItems(
            id = System.currentTimeMillis(),
            image = R.mipmap.img_outfit_05,
            title = "Red shirt and lather pants",
            price = 99,
            category = "category2"
        ),

        ProductItems(
            id = System.currentTimeMillis(),
            image = R.mipmap.img_outfit_07,
            title = "Pink shirt",
            price = 59,
            category = "category3"
        )
    )
}