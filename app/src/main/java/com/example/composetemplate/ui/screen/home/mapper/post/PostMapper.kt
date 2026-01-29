package com.example.composetemplate.ui.screen.home.mapper.post

import com.example.composetemplate.domain.model.post.Post
import com.example.composetemplate.ui.screen.home.model.post.PostModel
import com.example.composetemplate.ui.util.formatTimestamp

fun Post.toPresentation() =
    PostModel(
        id = id,
        avatar = avatar,
        postDate = formatTimestamp(postDate),
        firstName = firstName,
        lastName = lastName,
        fullName = fullName,
        images = images,
        commentsCount = commentsCount.toString().plus(" Comments"),
        likesCount = likesCount.toString().plus(" Likes"),
        postDesc = postDesc,
        canComment = canComment,
        canPostPhoto = canPostPhoto
    )

fun List<Post>.toPresentation() = this.map { it.toPresentation() }