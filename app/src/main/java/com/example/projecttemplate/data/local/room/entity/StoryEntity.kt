package com.example.projecttemplate.data.local.room.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "story")
data class StoryEntity(
    @PrimaryKey
    val id: Int,
    val title: String,
    val cover: String?
)