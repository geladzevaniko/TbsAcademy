package com.example.composetemplate.domain.model.story

data class Story (
    val id : Int,
    val title: String,
    val cover: String? = null,
)