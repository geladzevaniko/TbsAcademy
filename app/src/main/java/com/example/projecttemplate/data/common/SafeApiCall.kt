package com.example.projecttemplate.data.common

import okio.IOException
import retrofit2.HttpException


suspend fun <T> safeApiCall(apiCall: suspend () -> retrofit2.Response<T>): Resource<T> {
    return try {
        val response = apiCall()

        if (response.isSuccessful) {
            val body = response.body()
            if (body != null) {
                Resource.Success(body)
            } else {
                Resource.Error(response.message())
            }
        } else {
            val error = response.errorBody()?.string()
            Resource.Error(error.orEmpty())
        }
    } catch (e: IOException) {
        Resource.Error(e.message.orEmpty(), e)
    } catch (e: HttpException) {
        Resource.Error(e.message.orEmpty(), e)
    } catch (e: HttpException) {
        Resource.Error(e.message.orEmpty(), e)
    } catch (e: Exception) {
        Resource.Error(e.message.orEmpty(), e)
    }
}