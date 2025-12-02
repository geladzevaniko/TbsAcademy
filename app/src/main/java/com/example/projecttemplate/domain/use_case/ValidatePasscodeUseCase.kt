package com.example.projecttemplate.domain.use_case

import javax.inject.Inject

class ValidatePasscodeUseCase @Inject constructor() {
    operator fun invoke(input: List<String>): Boolean{
        val validPasscode = listOf("0", "9", "3", "4")
        return input == validPasscode
    }
}