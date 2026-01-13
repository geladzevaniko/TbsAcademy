package com.example.projecttemplate.domain.repository

import com.example.projecttemplate.domain.common.Resource
import kotlinx.coroutines.flow.Flow

interface UploadImgRepository {
    suspend fun uploadImg(imageUri: String) : Flow<Resource<String>>
}