package com.example.projecttemplate.data.remote.model.story

import kotlinx.serialization.Serializable

@Serializable
data class PostDto (
    val id: Int,
    val avatar: String?,
    val postDate: Int,
    val firstName: String,
    val lastName: String,
    val images: List<String>,
    val commentsCount: Int,
    val likesCount: Int,
    val postDesc: String?,
    val canComment: Boolean,
    val canPostPhoto: Boolean,
)