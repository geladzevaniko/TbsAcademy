package com.example.composetemplate.domain.usecase

import com.example.composetemplate.domain.common.Resource
import com.example.composetemplate.domain.model.FieldModel
import com.example.composetemplate.domain.repository.FieldRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FetchFieldUseCase @Inject constructor(
    private val repository: FieldRepository
) {
    suspend operator fun invoke():  Flow<Resource<List<List<FieldModel>>>>{
        return repository.fetchField()
    }
}