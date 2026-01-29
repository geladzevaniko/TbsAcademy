package com.example.composetemplate.ui.screen.home.mapper.story

import com.example.composetemplate.domain.model.story.Story
import com.example.composetemplate.ui.screen.home.model.story.StoryModel


fun Story.toPresentation() =
    StoryModel(
        id = id,
        title = title,
        cover = cover
    )

fun List<Story>.toPresentation() = this.map { it.toPresentation() }
