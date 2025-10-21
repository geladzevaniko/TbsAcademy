package com.example.homework8.view_model

import androidx.lifecycle.ViewModel
import com.example.homework8.model.User

class SharedViewModel : ViewModel() {
    val userList = mutableListOf<User>()
    var deletedUsersQuantity = 0
}