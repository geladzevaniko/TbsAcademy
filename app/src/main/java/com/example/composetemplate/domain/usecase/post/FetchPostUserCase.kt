package com.example.composetemplate.domain.usecase.post

import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.post.Post
import com.example.composetemplate.domain.repository.post.PostRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FetchPostUserCase @Inject constructor(
    private val repository: PostRepository
) {
    suspend operator fun invoke() :  Flow<Resource<List<Post>>>{
        return repository.fetchPost()
    }
}