package com.example.projecttemplate.data.local.room.model.habit

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "habit")
data class HabitEntity (
    @PrimaryKey val id: String,
    val title: String,
    @ColumnInfo("user_id")
    val userId: String,
    val description: String? = null,
    val color: String,
    val frequency: String,
    @ColumnInfo("start_date")
    val startDate: String,
    @ColumnInfo("start_time")
    val startTime: String,
    @ColumnInfo("is_active")
    val isActive: Boolean,
    @ColumnInfo("created_at")
    val createdAt: String?,
    val isSynced: Boolean = false
)