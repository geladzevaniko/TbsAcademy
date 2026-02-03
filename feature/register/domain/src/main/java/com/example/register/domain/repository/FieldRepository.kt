package com.example.register.domain.repository

import com.example.core.domain.util.Resource
import com.example.register.domain.model.FieldModel
import kotlinx.coroutines.flow.Flow

interface FieldRepository {
    suspend fun fetchField() : Flow<Resource<List<List<FieldModel>>>>
}