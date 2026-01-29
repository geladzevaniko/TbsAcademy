package com.example.composetemplate.data.remote.mapper.post

import com.example.composetemplate.data.remote.dto.post.PostDto
import com.example.composetemplate.domain.model.post.Post

fun PostDto.toDomain() =
    Post(
        id = id,
        avatar = avatar,
        postDate = postDate,
        firstName = firstName,
        lastName = lastName,
        fullName = firstName.plus(" ").plus(lastName),
        images = images,
        commentsCount = commentsCount,
        likesCount = likesCount,
        postDesc = postDesc,
        canComment = canComment,
        canPostPhoto = canPostPhoto
    )

fun List<PostDto>.toDomain() = this.map { it.toDomain() }