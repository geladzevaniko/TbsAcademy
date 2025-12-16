package com.example.projecttemplate.data.repository.register
import com.example.projecttemplate.data.common.ProjectKeys.FIRST_NAME
import com.example.projecttemplate.domain.Resource
import com.example.projecttemplate.domain.model.register.RegisterUser
import com.example.projecttemplate.domain.repository.register.RegisterRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.providers.builtin.Email
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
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
                data = buildJsonObject {
                    put(FIRST_NAME, user.userName)
                }
            }

            emit(Resource.Success(Unit))

        } catch (e: Exception) {
            emit(Resource.Error(e.message.orEmpty()))
        } finally {
            emit(Resource.Loader(false))
        }
    }
}