package com.example.composetemplate.data.remote.mapper.story

import com.example.composetemplate.data.remote.dto.story.StoryDto
import com.example.composetemplate.domain.model.story.Story


fun StoryDto.toDomain() =
    Story(
        id = id,
        title = title,
        cover = cover
    )

fun List<StoryDto>.toDomain() = this.map { it.toDomain() }