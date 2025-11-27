package com.example.projecttemplate.presentation.screen.local_profile

import com.example.projecttemplate.presentation.base_side_effect.BaseSideEffect

sealed interface LocalProfileSideEffect : BaseSideEffect{
    data object NavigateToAddUser : LocalProfileSideEffect
}