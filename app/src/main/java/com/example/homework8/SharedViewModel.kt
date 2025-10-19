package com.example.homework8
import androidx.lifecycle.ViewModel


class SharedViewModel : ViewModel() {
    val userList = mutableListOf<MutableList<String>>()
    var deletedUsersQuantity = 0
}