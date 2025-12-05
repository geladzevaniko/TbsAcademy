package com.example.projecttemplate.domain.common

sealed class Resource<out D> {
    data class Success<out D>(val data: D) : Resource<D>()
    data class Error(val errorMessage: String) : Resource<Nothing>()
    data class Loader (val isLoading: Boolean) : Resource<Nothing>()
}