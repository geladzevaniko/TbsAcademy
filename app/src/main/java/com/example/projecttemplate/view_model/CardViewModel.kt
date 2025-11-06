package com.example.projecttemplate.view_model

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.projecttemplate.models.CardItem
import com.example.projecttemplate.utility.JsonUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class CardViewModel(application: Application) : AndroidViewModel(application) {

    private val _cardList = MutableStateFlow<List<CardItem>>(emptyList())
    val cardList = _cardList.asStateFlow()

    fun loadCards() {
        val context = getApplication<Application>().applicationContext
        _cardList.value = JsonUtils.loadCardsInformation(context)
    }

    fun addNewCard(newCard: CardItem){
        _cardList.value += newCard
    }

    fun deleteCard(selectedCard: CardItem){
        _cardList.value = _cardList.value.filter { it.id != selectedCard.id }
    }
}