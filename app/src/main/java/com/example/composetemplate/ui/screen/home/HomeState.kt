package com.example.composetemplate.ui.screen.home

import com.example.composetemplate.ui.screen.home.model.post.PostModel
import com.example.composetemplate.ui.screen.home.model.story.StoryModel

data class HomeState (
    val isLoading: Boolean = false,
    val storyList: List<StoryModel> = emptyList(),
    val postList: List<PostModel> = emptyList()
)