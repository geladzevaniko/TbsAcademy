package com.example.projecttemplate.data.common

import android.database.sqlite.SQLiteConstraintException
import android.database.sqlite.SQLiteFullException
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

fun exceptionToMessage(e: Exception): String {
    return when (e) {

        is UnknownHostException ->
            "No internet connection"

        is SocketTimeoutException -> {
            "Connection timed out"
        }

        is HttpException ->
            "Server error: ${e.code()}"

        is IOException ->
            "Network error occurred"

        is SerializationException ->
            "Invalid data format from server"

        is SQLiteConstraintException ->
            "Database constraint error"

        is SQLiteFullException ->
            "Storage is full"

        is IllegalStateException ->
            "Internal storage error"

        else ->
            e.message ?: "Unexpected error occurred"
    }
}
