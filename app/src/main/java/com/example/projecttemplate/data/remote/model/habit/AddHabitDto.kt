package com.example.projecttemplate.data.remote.model.habit

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AddHabitDto(
    val id: String,
    @SerialName("user_id")
    val userId: String,
    val title: String,
    val description: String? = null,
    val color: String,
    val frequency: String,
    @SerialName("start_date")
    val startDate: String,
    @SerialName("start_time")
    val startTime: String,
    @SerialName("is_active")
    val isActive: Boolean,
    @SerialName("created_at")
    val createdAt: String?
)