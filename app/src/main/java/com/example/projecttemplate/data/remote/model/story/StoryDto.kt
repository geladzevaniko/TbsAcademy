package com.example.projecttemplate.data.remote.model.story

import kotlinx.serialization.Serializable

@Serializable
data class StoryDto (
    val title: String,
    val cover: String? = null,
)