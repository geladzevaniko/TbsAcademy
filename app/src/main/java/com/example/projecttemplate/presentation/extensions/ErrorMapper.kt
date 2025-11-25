package com.example.projecttemplate.presentation.extensions

import android.content.Context
import com.example.projecttemplate.R
import java.io.IOException
import retrofit2.HttpException

fun Throwable.toUserFriendlyMessage(context: Context): String {
    return when (this) {
        is IOException-> context.getString(R.string.error_no_internet)
        is HttpException -> when (this.code()) {
            401 -> context.getString(R.string.error_unauthorized)
            404 -> context.getString(R.string.error_not_found)
            500 -> context.getString(R.string.error_server)
            else -> context.getString(R.string.error_http_code, this.code())
        }

        else -> context.getString(R.string.error_unknown)
    }
}