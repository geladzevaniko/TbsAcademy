package com.example.projecttemplate.data.common


import okio.IOException
import retrofit2.HttpException
import retrofit2.Response
import javax.inject.Inject


class HandleResponse @Inject constructor(){
    suspend fun <T> safeApiCall(apiCall: suspend () -> Response<T>): Resource<T> {
        return try {
            val response = apiCall()
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Resource.Success(body)
                } else {
                    Resource.Error("Empty response")
                }
            } else {
                Resource.Error(response.errorBody()?.string().orEmpty())
            }
        } catch (e: Exception) {
            when(e){
                is IOException -> Resource.Error(e.message.orEmpty())
                is HttpException ->Resource.Error(e.message.orEmpty())
                else ->  Resource.Error(e.message.orEmpty())
            }
        }
    }
}
