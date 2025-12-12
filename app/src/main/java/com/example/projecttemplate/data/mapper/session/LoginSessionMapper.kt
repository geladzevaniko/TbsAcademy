package com.example.projecttemplate.data.mapper.session

import com.example.projecttemplate.data.local.model.session.Session
import com.example.projecttemplate.domain.model.login.LoginSessionDomain

fun LoginSessionDomain.toDomain(
    now: Long = System.currentTimeMillis()
): Session? {
    val access = accessToken ?: return null
    val refresh = refreshToken ?: return null
    val expires = expiresIn ?: return null

    return Session(
        accessToken = access,
        refreshToken = refresh,
        expiresAt = now + expires * 1000
    )
}
