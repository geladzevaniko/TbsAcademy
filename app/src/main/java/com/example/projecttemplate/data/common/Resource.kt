package com.example.projecttemplate.data.common

sealed class Resource<out D> {
    data class Success<out D>(val data: D) : Resource<D>()
    data class Error(
        val errorMessage: String,
        val throwable: Throwable? = null
    ) : Resource<Nothing>()
    data class Loader<out D>(val isLoading: Boolean) : Resource<D>()
}