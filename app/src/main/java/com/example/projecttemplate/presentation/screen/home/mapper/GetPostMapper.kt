package com.example.projecttemplate.presentation.screen.home.mapper

import com.example.projecttemplate.domain.model.GetPost
import com.example.projecttemplate.domain.model.GetStory
import com.example.projecttemplate.presentation.screen.home.model.PostModel


fun GetPost.toPresentation() = PostModel(
    id = id,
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

fun List<GetPost>.toPresentation() = this.map { it.toPresentation() }
