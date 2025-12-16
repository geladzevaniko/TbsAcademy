package com.example.projecttemplate.data.repository.user

import com.example.projecttemplate.data.common.ProjectKeys.FIRST_NAME
import com.example.projecttemplate.domain.model.login.LoginUserDomain
import com.example.projecttemplate.domain.repository.user.UserRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.gotrue.auth
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonPrimitive
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val supabase: SupabaseClient
) : UserRepository {
    override fun getCurrentUser(): LoginUserDomain? {
        val user = supabase.auth.currentUserOrNull() ?: return null

        val fullName = user.userMetadata
            ?.get(FIRST_NAME)
            ?.jsonPrimitive
            ?.contentOrNull

        return LoginUserDomain(
            id = user.id,
            email = user.email,
            fullName = fullName,
            createdAt = user.createdAt.toString()
        )
    }
}