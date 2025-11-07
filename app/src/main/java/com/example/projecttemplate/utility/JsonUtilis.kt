package com.example.projecttemplate.utility

import android.content.Context
import com.example.projecttemplate.R
import com.example.projecttemplate.models.FieldItems
import kotlinx.serialization.json.Json

object JsonUtils {
    fun loadFieldsInformation(context: Context): List<List<FieldItems>> {
        val inputStream = context.resources.openRawResource(R.raw.field)
        val jsonString = inputStream.bufferedReader().use { it.readText() }
        return Json.decodeFromString(jsonString)
    }
}