package com.example.projecttemplate.domain.repository

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.GetPost
import kotlinx.coroutines.flow.Flow

interface  PostRepository {
    suspend fun getPost(): Flow<Resource<List<GetPost>>>
}