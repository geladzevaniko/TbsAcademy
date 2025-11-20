package com.example.projecttemplate.data.remote.auth.models

import com.example.projecttemplate.data.repository.TokenProvider
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(private val tokenProvider: TokenProvider) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {

        val token = tokenProvider.getToken()

        val request = chain.request()
            .newBuilder()
            .addHeader("x-api-key", "reqres-free-v1")
            .apply {
                if (!token.isNullOrEmpty()){
                    addHeader("Authorization", "Bearer $token")
                }
            }
            .build()

        return chain.proceed(request)
    }
}