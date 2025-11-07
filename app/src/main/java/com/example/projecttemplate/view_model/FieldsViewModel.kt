package com.example.projecttemplate.view_model

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.projecttemplate.models.FieldItems
import com.example.projecttemplate.utility.JsonUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class FieldsViewModel (application: Application) : AndroidViewModel(application) {

    private val _fieldList = MutableStateFlow<List<List<FieldItems>>>(emptyList())
    val fieldList = _fieldList.asStateFlow()

    fun loadFields() {
        val context = getApplication<Application>().applicationContext
        _fieldList.value = JsonUtils.loadFieldsInformation(context)
    }
}