package com.example.projecttemplate.domain.repository

interface TokenPrefRepository {
    suspend fun saveToken(token: String)
    suspend fun getToken(): String?
    suspend fun clearToken()
}