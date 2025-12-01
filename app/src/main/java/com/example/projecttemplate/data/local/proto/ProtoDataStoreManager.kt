package com.example.projecttemplate.data.local.proto

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import com.example.projecttemplate.UsersPrefs
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

val Context.usersPrefsDataStore: DataStore<UsersPrefs> by dataStore(
    fileName = "users_prefs.pb",
    serializer = UserPrefsSerializer
)

class ProtoDataStoreExtensions @Inject constructor(
    @ApplicationContext private val context: Context){


    suspend fun update(update: (UsersPrefs) -> UsersPrefs){
        context.usersPrefsDataStore.updateData { prefs -> update(prefs) }
    }

    fun read() : Flow<UsersPrefs> = context.usersPrefsDataStore.data

    suspend fun clear(){
        context.usersPrefsDataStore.updateData { UsersPrefs.getDefaultInstance() }
    }
}