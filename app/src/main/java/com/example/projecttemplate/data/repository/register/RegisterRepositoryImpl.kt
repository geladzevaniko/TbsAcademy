package com.example.projecttemplate.data.repository.register

import com.example.projecttemplate.data.common.HandleResponse
import com.example.projecttemplate.data.common.asResource
import com.example.projecttemplate.data.mapper.register.toData
import com.example.projecttemplate.data.mapper.register.toDomain
import com.example.projecttemplate.data.remote.service.register.RegisterService
import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.register.RegisterResponseDomain
import com.example.projecttemplate.domain.model.register.RegisterUser
import com.example.projecttemplate.domain.repository.register.RegisterRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.gotrue.OtpType
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.providers.builtin.Email
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class RegisterRepositoryImpl @Inject constructor(
    private val supabase: SupabaseClient,
) : RegisterRepository{

    override fun register(
        user: RegisterUser
    ): Flow<Resource<Unit>> = flow {

        emit(Resource.Loader(true))

        try {
            supabase.auth.signUpWith(Email) {
                email = user.email
                password = user.password
            }

            emit(Resource.Success(Unit))

        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Registration failed"))
        } finally {
            emit(Resource.Loader(false))
        }
    }
}