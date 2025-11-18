package com.example.projecttemplate.data.remote.auth.network

import com.example.projecttemplate.App
import com.example.projecttemplate.BuildConfig
import com.example.projecttemplate.data.remote.auth.models.AuthInterceptor
import com.example.projecttemplate.data.remote.users.network.UsersService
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

    private val json = Json { ignoreUnknownKeys = true }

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

    private val retrofit by lazy {
        val contentType = "application/json".toMediaType()
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(json.asConverterFactory(contentType))
            .build()
    }

//    val authApi: AuthService by lazy { retrofit.create(AuthService::class.java) }
    val loginApi: LoginService by lazy { retrofit.create(LoginService::class.java) }
    val registerApi: RegisterService by lazy { retrofit.create(RegisterService::class.java) }
    val usersApi: UsersService by lazy { retrofit.create(UsersService::class.java) }

}
