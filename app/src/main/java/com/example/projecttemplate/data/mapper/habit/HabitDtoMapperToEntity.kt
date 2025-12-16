package com.example.projecttemplate.data.mapper.habit

import com.example.projecttemplate.data.local.room.model.habit.HabitEntity
import com.example.projecttemplate.data.remote.model.habit.HabitDto

fun HabitDto.toEntity() = HabitEntity(
    id = id,
    title = title,
    description = description,
    color = color,
    frequency = frequency,
    startDate = startDate,
    startTime = startTime,
    isActive = isActive,
    createdAt = createdAt
)
