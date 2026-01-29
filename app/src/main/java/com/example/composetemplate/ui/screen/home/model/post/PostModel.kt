package com.example.composetemplate.ui.screen.home.model.post

data class PostModel (
    val id: Int,
    val avatar: String?,
    val postDate: String,
    val firstName: String,
    val lastName: String,
    val fullName: String,
    val images: List<String>,
    val commentsCount: String,
    val likesCount: String,
    val postDesc: String?,
    val canComment: Boolean,
    val canPostPhoto: Boolean,
)