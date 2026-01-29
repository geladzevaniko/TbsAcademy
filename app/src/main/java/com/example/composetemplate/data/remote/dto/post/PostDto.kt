package com.example.composetemplate.data.remote.dto.post

import kotlinx.serialization.Serializable

@Serializable
data class PostDto (
    val id: Int,
    val avatar: String?,
    val postDate: Long,
    val firstName: String,
    val lastName: String,
    val images: List<String>,
    val commentsCount: Int,
    val likesCount: Int,
    val postDesc: String?,
    val canComment: Boolean,
    val canPostPhoto: Boolean,
)