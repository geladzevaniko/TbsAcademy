package com.example.projecttemplate.data.local

import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object PreferencesKeys {
    val TOKEN = stringPreferencesKey("jwt_token")
    val USER_ID = intPreferencesKey("user_id")
}