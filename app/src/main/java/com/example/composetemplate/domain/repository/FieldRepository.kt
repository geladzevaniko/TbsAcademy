package com.example.composetemplate.domain.repository

import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.FieldModel
import kotlinx.coroutines.flow.Flow

interface FieldRepository {
    suspend fun fetchField() : Flow<Resource<List<List<FieldModel>>>>
}