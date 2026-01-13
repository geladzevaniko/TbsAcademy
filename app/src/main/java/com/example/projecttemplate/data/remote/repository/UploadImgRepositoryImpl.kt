package com.example.projecttemplate.data.remote.repository

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.repository.UploadImgRepository
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import com.example.projecttemplate.data.local.image.ImageCompressor
import kotlinx.coroutines.tasks.await

class UploadImgRepositoryImpl @Inject constructor(
    private val storage: FirebaseStorage,
    private val compressor: ImageCompressor
) : UploadImgRepository {
    override suspend fun uploadImg(imageUri: String): Flow<Resource<String>> = flow {
        try {
            emit(Resource.Loader(true))
            val compressedBytes = compressor.compress(imageUri, quality = 80)

            val fileName = "images/${System.currentTimeMillis()}.jpg"
            val imageRef = storage.reference.child(fileName)
            imageRef.putBytes(compressedBytes).await()

            val downloadUri = imageRef.downloadUrl.await()
            emit(Resource.Success(downloadUri.toString()))
            emit(Resource.Loader(false))
        } catch (e: Exception) {
            emit(Resource.Error(errorMessage = e.toString()))
        }
    }

}