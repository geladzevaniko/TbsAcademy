package com.example.projecttemplate.domain.user_case

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.GetPost
import com.example.projecttemplate.domain.repository.PostRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPostUseCase @Inject constructor(
    private val repository: PostRepository
){
    suspend operator fun invoke(): Flow<Resource<List<GetPost>>> {
        return repository.getPost()
    }
}
