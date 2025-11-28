package com.example.projecttemplate.data.data_store.proto

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import com.example.projecttemplate.UsersPrefs
import com.example.projecttemplate.data.data_store.proto.UserPrefsSerializer
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

val Context.usersPrefsDataStore: DataStore<UsersPrefs> by dataStore(
    fileName = "users_prefs.pb",
    serializer = UserPrefsSerializer
)

class ProtoDataStoreExtensions @Inject constructor(
    @ApplicationContext private val context: Context){

    suspend fun saveUserData(firstName: String, lastName: String, email: String){
        context.usersPrefsDataStore.updateData { prefs ->
            prefs.toBuilder()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setEmail(email)
                .build()
        }
    }

    fun readUserData() : Flow<UsersPrefs> = context.usersPrefsDataStore.data

    suspend fun clearUserData(){
        context.usersPrefsDataStore.updateData { prefs ->
            prefs.toBuilder()
                .clear()
                .build()
        }
    }
}