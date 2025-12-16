package com.example.projecttemplate.data.mapper.habit

import com.example.projecttemplate.data.local.room.model.habit.HabitEntity
import com.example.projecttemplate.domain.model.habit.AddHabit

fun AddHabit.toEntity() = HabitEntity(
    id = userId,
    userId = userId,
    title = title,
    description = description,
    color = color,
    frequency = frequency,
    startDate = startDate.toString(),
    startTime = startTime.toString(),
    isActive = isActive,
    createdAt = createdAt
)
