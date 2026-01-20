package com.example.homework33.data.remote.repository.register

import android.util.Log
import com.example.homework33.data.remote.mapper.register.toDomain
import com.example.homework33.domain.common.Resource
import com.example.homework33.domain.model.register.RegisterResponse
import com.example.homework33.domain.repository.register.RegisterRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import java.lang.Exception
import javax.inject.Inject

class RegisterRepositoryImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth
) : RegisterRepository {
    override suspend fun login(
        email: String,
        password: String
    ): Flow<Resource<RegisterResponse>> = flow {
        try {
            Log.d("USER_INFO", "$email $password")
            emit(Resource.Loader(true))
            val result = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
            emit(Resource.Success(result.toDomain()))
        } catch (e: Exception) {
            emit(Resource.Error(errorMessage = e.message.orEmpty()))
        } finally {
            emit(Resource.Loader(false))
        }
    }
}