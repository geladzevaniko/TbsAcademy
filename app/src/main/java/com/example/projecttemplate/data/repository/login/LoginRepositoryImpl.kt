package com.example.projecttemplate.data.repository.login

import com.example.projecttemplate.data.common.HandleResponse
import com.example.projecttemplate.data.common.asResource
import com.example.projecttemplate.data.mapper.login.toData
import com.example.projecttemplate.data.mapper.login.toDomain
import com.example.projecttemplate.data.remote.service.login.LoginService
import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.login.LoginResponseDomain
import com.example.projecttemplate.domain.model.login.LoginUser
import com.example.projecttemplate.domain.repository.login.LoginRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.providers.builtin.Email
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class LoginRepositoryImpl @Inject constructor(
    private val supabase: SupabaseClient
) : LoginRepository{

    override fun login(
        user: LoginUser
    ): Flow<Resource<Unit>> = flow {

        emit(Resource.Loader(true))

        try {
            supabase.auth.signInWith(Email) {
                email = user.email
                password = user.password
            }

            emit(Resource.Success(Unit))

        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Login failed"))
        } finally {
            emit(Resource.Loader(false))
        }
    }

}