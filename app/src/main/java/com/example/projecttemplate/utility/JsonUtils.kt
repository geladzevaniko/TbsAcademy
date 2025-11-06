package com.example.projecttemplate.utility

import android.content.Context
import com.example.projecttemplate.R
import com.example.projecttemplate.models.CardItem
import kotlinx.serialization.json.Json

object JsonUtils {
    fun loadCardsInformation(context: Context) : List<CardItem>{
        val inputStream = context.resources.openRawResource(R.raw.cards)
        val jsonString = inputStream.bufferedReader().use { it.readText() }
        return Json.decodeFromString(jsonString)
    }
}