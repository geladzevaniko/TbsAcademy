package com.example.homework33.data.remote.repository.login

import com.example.homework33.data.remote.mapper.login.toDomain
import com.example.homework33.domain.common.Resource
import com.example.homework33.domain.model.login.LoginResponse
import com.example.homework33.domain.repository.login.LoginRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class LoginRepositoryImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth
) : LoginRepository {
    override suspend fun login(
        email: String,
        password: String
    ): Flow<Resource<LoginResponse>> = flow {
        try {
            emit(Resource.Loader(true))
            val result = firebaseAuth.signInWithEmailAndPassword(email, password).await()
            emit(Resource.Success(result.toDomain()))
        } catch (e: Exception) {
            emit(Resource.Error(e.message.orEmpty()))
        } finally {
            emit(Resource.Loader(false))
        }
    }
}