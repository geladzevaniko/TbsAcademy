package com.example.composetemplate.data.remote.dto.story

import kotlinx.serialization.Serializable

@Serializable
data class StoryDto (
    val id: Int,
    val title: String,
    val cover: String? = null,
)