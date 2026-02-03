package com.example.register.domain.usecase

import com.example.core.domain.util.Resource
import com.example.register.domain.model.FieldModel
import com.example.register.domain.repository.FieldRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FetchFieldUseCase @Inject constructor(
    private val repository: FieldRepository
) {
    suspend operator fun invoke():  Flow<Resource<List<List<FieldModel>>>>{
        return repository.fetchField()
    }
}