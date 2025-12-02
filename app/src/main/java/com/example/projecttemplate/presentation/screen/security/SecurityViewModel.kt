package com.example.projecttemplate.presentation.screen.security

import com.example.projecttemplate.R
import com.example.projecttemplate.domain.use_case.ValidatePasscodeUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import com.example.projecttemplate.presentation.screen.security.model.NumpadItem
import com.example.projecttemplate.presentation.screen.security.model.NumpadType
import com.example.projecttemplate.presentation.screen.security.model.ButtonUsage
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class SecurityViewModel @Inject constructor(
    private val validatePasscodeUseCase: ValidatePasscodeUseCase
) : BaseViewModel<SecuritySideEffect>(){

    private val _numpadList = MutableStateFlow<List<NumpadItem>>(emptyList())
    val numpadList = _numpadList.asStateFlow()

    private val _passcode = MutableStateFlow<List<String>>(emptyList())
    val passcode = _passcode.asStateFlow()


    fun onEvent(event: SecurityEvent){
        when(event){
            is SecurityEvent.GetPassCode -> getPassCode(event.passCodeNum)
            SecurityEvent.RemoveLastDigit -> removeLastDigit()
        }
    }

    private fun getPassCode(passCodeNum: String){
        _passcode.value = _passcode.value + passCodeNum
        checkPassCode()
    }

    private fun removeLastDigit(){
        _passcode.value = _passcode.value.drop(1)
    }

    private fun checkPassCode(){
        if (_passcode.value.size == 4){
            if (validatePasscodeUseCase(_passcode.value)){
                sendEmit(SecuritySideEffect.ShowMessage(R.string.success))
                _passcode.value = emptyList()
            }else{
                _passcode.value = emptyList()
            }
        }
    }


    init {
        _numpadList.value = listOf(
            NumpadItem(id = 2, text = "2"),
            NumpadItem(id = 1, text = "1"),
            NumpadItem(id = 3, text = "3"),
            NumpadItem(id = 4, text = "4"),
            NumpadItem(id = 5, text = "5"),
            NumpadItem(id = 6, text = "6"),
            NumpadItem(id = 7, text = "7"),
            NumpadItem(id = 8, text = "8"),
            NumpadItem(id = 9, text = "9"),
            NumpadItem(id = 11, icon = R.drawable.ic_touch_id, type = NumpadType.IMAGE_BUTTON, usage = ButtonUsage.FINGERPRINT),
            NumpadItem(id = 10, text = "0"),
            NumpadItem(id = 12, icon = R.drawable.ic_backspace, type = NumpadType.IMAGE_BUTTON, usage = ButtonUsage.BACKSPACE),
        )
    }
}