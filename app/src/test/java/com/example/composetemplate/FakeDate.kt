package com.example.composetemplate

import com.example.composetemplate.domain.model.post.Post
import com.example.composetemplate.domain.model.story.Story

object FakeDate {
    fun fakeStoryList(): List<Story> = listOf(
        Story(
            id = 1,
            title = "Mount Kazbek",
            cover = "https://i.ibb.co/cKHT18R6/cover-photo-1-scaled.png"
        )
    )

    fun fakePostList(): List<Post> = listOf(
        Post(
            id = 1,
            avatar = "https://randomuser.me/api/portraits/men/32.jpg",
            postDate = 1706428800000,
            firstName = "Giorgi",
            lastName = "Giorgi",
            fullName = "Giorgi",
            images = listOf(
                "https://randomuser.me/api/portraits/men/32.jpg",
                "https://randomuser.me/api/portraits/men/32.jpg"
            ),
            commentsCount = 12,
            likesCount = 89,
            postDesc = "aba",
            canComment = true,
            canPostPhoto = false
        )
    )
}