package com.example.projecttemplate.data.repository.pushnotification

import com.example.projecttemplate.domain.common.Resource
import com.example.projecttemplate.domain.repository.pushnotification.FcmRepository
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.suspendCancellableCoroutine
import javax.inject.Inject
import kotlin.coroutines.resumeWithException

class FcmRepositoryImpl @Inject constructor() : FcmRepository {
    override suspend fun getFcmToken(): Flow<Resource<String>> = flow {
        emit(Resource.Loader(true))

        val token = suspendCancellableCoroutine<String> { cont ->
            FirebaseMessaging.getInstance().token
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        cont.resume(task.result, null)
                    } else {
                        cont.resumeWithException(
                            task.exception ?: Exception("FCM token error")
                        )
                    }
                }
        }
        emit(Resource.Success(token))
    }.catch { e ->
        emit(Resource.Error(e.message ?: "Unknown FCM error"))
    }.onCompletion {
        emit(Resource.Loader(false))
    }
}


