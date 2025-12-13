package com.example.projecttemplate.data.mapper.session

import com.example.projecttemplate.data.local.model.session.Session
import com.example.projecttemplate.domain.model.login.LoginResponseDomain

fun LoginResponseDomain.toData(
    now: Long = System.currentTimeMillis()
): Session? {
    val access = accessToken ?: return null
    val refresh = refreshToken ?: return null

    val expiresAtMillis = when {
        expiresAt != null -> expiresAt * 1000
        expiresIn != null -> now + expiresIn * 1000
        else -> return null
    }

    return Session(
        accessToken = access,
        refreshToken = refresh,
        expiresAt = expiresAtMillis
    )
}
