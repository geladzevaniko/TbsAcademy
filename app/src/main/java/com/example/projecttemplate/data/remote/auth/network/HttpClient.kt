package com.example.projecttemplate.data.remote.auth.network

import com.example.projecttemplate.App
import com.example.projecttemplate.BuildConfig
import com.example.projecttemplate.data.remote.auth.models.AuthInterceptor
import com.example.projecttemplate.data.repository.TokenProvider
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit


@OptIn(ExperimentalSerializationApi::class)
object HttpClient {

    private const val BASE_URL = "https://reqres.in/"

    private val json = Json {
        ignoreUnknownKeys = true
    }

    private val client by lazy {

        val builder = OkHttpClient.Builder()

        if (BuildConfig.DEBUG){
            val logging = HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }
            builder.addInterceptor(logging)
        }

        builder
            .addInterceptor(AuthInterceptor(TokenProvider(App.instance)))
            .build()
    }

    val api: AuthService by lazy {
        val contentType = "application/json".toMediaType()

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(json.asConverterFactory(contentType))
            .build()
            .create(AuthService::class.java)
    }
}
