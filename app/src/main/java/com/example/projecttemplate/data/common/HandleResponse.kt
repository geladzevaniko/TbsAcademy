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
        } catch (e: IOException) {
            Resource.Error(e.message.orEmpty())
        } catch (e: HttpException){
            Resource.Error(e.message.orEmpty())
        } catch (e: IllegalStateException){
            Resource.Error(e.message.orEmpty())
        }catch (e: Exception){
            Resource.Error(e.message.orEmpty())
        }
    }
}
