package com.example.projecttemplate.data.mapper.story

import com.example.projecttemplate.data.local.room.entity.StoryEntity
import com.example.projecttemplate.domain.model.GetStory

fun StoryEntity.toDomain() = GetStory(
    id = id,
    title = title,
    cover = cover,
)

