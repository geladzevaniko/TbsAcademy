package com.example.projecttemplate.presentation.screen.home

import com.example.projecttemplate.presentation.screen.home.model.PostModel
import com.example.projecttemplate.presentation.screen.home.model.StoryModel


data class HomeState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val storyList: List<StoryModel> = emptyList(),
    val postList: List<PostModel> = emptyList()
)