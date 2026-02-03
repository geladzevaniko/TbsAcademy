package com.example.register.presentation.screen.register

import com.example.register.domain.usecase.FetchFieldUseCase
import com.example.core.presentation.util.BaseViewModel
import com.example.register.presentation.screen.mapper.toPresentationSection
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val fetchFieldUseCase: FetchFieldUseCase
): BaseViewModel<RegisterState, RegisterEvent, RegisterSideEffect>(RegisterState()){

    init {
        fetchField()
    }

    override fun onEvent(event: RegisterEvent) {
        when(event){
            is RegisterEvent.OnFieldChange -> {
                updateState {
                    copy(
                        fieldValues = fieldValues.toMutableMap().apply {
                            this[event.id] = event.value
                        }
                    )
                }
            }
            RegisterEvent.OnRegisterClick -> {
                validateAndSubmit()
            }
        }
    }

    private fun fetchField(){
        handleResponse(
            apiCall = { fetchFieldUseCase()},
            onSuccess = { updateState { copy(fieldGroup = it.toPresentationSection()) } },
            onError = { updateState { copy(error = it) }},
            onLoading = { updateState { copy(isLoading = it.isLoading) }}
        )
    }

    private fun validateAndSubmit() {
        val missingFields = mutableListOf<String>()

        val allFields = state.value.fieldGroup.flatten()
        val fieldValues = state.value.fieldValues

        allFields.forEach { field ->
            if (field.isActive && field.required) {
                val value = fieldValues[field.fieldId].orEmpty().trim()
                if (value.isEmpty()) {
                    missingFields.add(field.hint)
                }
            }
        }

        if (missingFields.isNotEmpty()) {
            val errorMessage = missingFields.joinToString(", ")
            emitSideEffect(RegisterSideEffect.ShowSnackBar(errorMessage))
        } else {
            updateState {
                copy(error = null)
            }
        }
    }

}