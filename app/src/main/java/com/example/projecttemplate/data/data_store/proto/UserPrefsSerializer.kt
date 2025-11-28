package com.example.projecttemplate.data.data_store.proto

import androidx.datastore.core.Serializer
import com.example.projecttemplate.UsersPrefs
import java.io.InputStream
import java.io.OutputStream

object UserPrefsSerializer : Serializer<UsersPrefs> {
    override val defaultValue: UsersPrefs =  UsersPrefs.getDefaultInstance()

    override suspend fun readFrom(input: InputStream)
    : UsersPrefs = UsersPrefs.parseFrom(input)


    override suspend fun writeTo(
        t: UsersPrefs,
        output: OutputStream
    ) = t.writeTo(output)


}