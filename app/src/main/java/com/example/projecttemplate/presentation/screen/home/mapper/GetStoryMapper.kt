package com.example.projecttemplate.presentation.screen.home.mapper


import com.example.projecttemplate.domain.model.GetStory
import com.example.projecttemplate.presentation.screen.home.model.StoryModel


fun GetStory.toPresentation() : StoryModel{
    return StoryModel(
        id = id,
        title = title,
        cover = cover
    )
}

fun List<GetStory>.toPresentation() = this.map { it.toPresentation() }
