package com.example.projecttemplate.domain.model


data class GetStory (
    val id : Int,
    val title: String?,
    val cover: String? = null,
)