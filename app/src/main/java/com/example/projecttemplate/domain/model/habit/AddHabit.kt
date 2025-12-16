package com.example.projecttemplate.domain.model.habit


data class AddHabit (
    val id: String,
    val userId: String,
    val title: String,
    val description: String? = null,
    val color: String,
    val frequency: String,
    val startDate: String,
    val startTime: String,
    val isActive: Boolean,
    val createdAt: String?
)