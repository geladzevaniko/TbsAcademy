package com.example.projecttemplate.data.local.room.entity

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "post")
data class PostEntity (
    @PrimaryKey
    val id: Int,
    val avatar: String?,
    val postDate: Long,
    val firstName: String,
    val lastName: String,
    val images: List<String>,
    val commentsCount: Int,
    val likesCount: Int,
    val postDesc: String?,
    val canComment: Boolean,
    val canPostPhoto: Boolean,
)