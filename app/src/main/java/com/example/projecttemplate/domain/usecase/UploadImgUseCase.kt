package com.example.projecttemplate.domain.usecase

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.repository.UploadImgRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UploadImgUseCase @Inject constructor(
    private val repository: UploadImgRepository
) {
    suspend operator fun invoke(imageUri: String) : Flow<Resource<String>> {
        return repository.uploadImg(imageUri)
    }
}