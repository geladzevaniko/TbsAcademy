package com.example.projecttemplate.data.mapper.post

import com.example.projecttemplate.data.local.room.entity.PostEntity
import com.example.projecttemplate.data.remote.model.story.PostDto


fun PostDto.toEntity() = PostEntity(
    id = (firstName + lastName + postDate).hashCode(),
    avatar = avatar,
    postDate = postDate,
    firstName = firstName,
    lastName = lastName,
    images = images,
    commentsCount = commentsCount,
    likesCount = likesCount,
    postDesc = postDesc,
    canComment = canComment,
    canPostPhoto = canPostPhoto
)