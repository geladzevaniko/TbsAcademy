@file:JvmName("AddHabitMapperKt")

package com.example.projecttemplate.data.mapper.habit

import com.example.projecttemplate.data.remote.model.habit.AddHabitDto
import com.example.projecttemplate.data.remote.model.habit.HabitDto
import com.example.projecttemplate.domain.model.habit.AddHabit


fun AddHabit.toData() = AddHabitDto(
    id = id,
    userId = userId,
    title = title,
    description = description,
    color = color,
    frequency = frequency,
    startDate = startDate,
    startTime = startTime,
    isActive = isActive,
    createdAt = createdAt
)