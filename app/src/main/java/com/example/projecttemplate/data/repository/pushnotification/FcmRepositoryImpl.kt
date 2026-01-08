package com.example.projecttemplate.data.repository.pushnotification

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.repository.pushnotification.FcmRepository
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import kotlin.coroutines.resumeWithException

class FcmRepositoryImpl @Inject constructor(
    private val firebaseMessaging: FirebaseMessaging
) : FcmRepository {
    override suspend fun getFcmToken(): Flow<Resource<String>> = flow {
        try {
            val token = firebaseMessaging.token.await()
            emit(Resource.Success(token))
        } catch (e: Exception) {
            emit(Resource.Error(e.message.orEmpty()))
        }
    }
}


