package com.example.projecttemplate.domain.use_case.register

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.model.register.Preregister
import com.example.projecttemplate.domain.repository.register.PreregisterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PreregisterUseCase @Inject constructor(
    private val repository: PreregisterRepository
){
    suspend operator fun invoke(preregister : Preregister) : Flow<Resource<Unit>>{
        return repository.preregister(preregister)
    }
}