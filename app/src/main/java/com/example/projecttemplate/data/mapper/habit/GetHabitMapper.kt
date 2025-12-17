package com.example.projecttemplate.data.mapper.habit

import com.example.projecttemplate.data.remote.model.habit.HabitDto
import com.example.projecttemplate.domain.model.habit.GetHabit

fun GetHabit.toData() = HabitDto(
    id = id,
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