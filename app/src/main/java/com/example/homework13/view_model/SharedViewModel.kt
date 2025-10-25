package com.example.homework13.view_model

import androidx.lifecycle.ViewModel
import com.example.homework13.models.AddressItem

class SharedViewModel : ViewModel() {
     var addressList = mutableListOf<AddressItem>()
}