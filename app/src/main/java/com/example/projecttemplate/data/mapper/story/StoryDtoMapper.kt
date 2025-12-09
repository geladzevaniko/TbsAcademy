package com.example.projecttemplate.data.mapper.story

import com.example.projecttemplate.data.local.room.entity.StoryEntity
import com.example.projecttemplate.data.remote.model.story.StoryDto

fun StoryDto.toEntity() = StoryEntity(
    id = (title + (cover ?: "")).hashCode(),
    title = title,
    cover = cover
)