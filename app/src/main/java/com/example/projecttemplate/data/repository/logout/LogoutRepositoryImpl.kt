package com.example.projecttemplate.data.repository.logout

import com.example.projecttemplate.domain.repository.logout.LogoutRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.gotrue.auth
import javax.inject.Inject

class LogoutRepositoryImpl @Inject constructor(
    private val supabase: SupabaseClient
) : LogoutRepository{
    override suspend fun logout() {
        supabase.auth.signOut()
    }
}