package com.example.projecttemplate.presentation.screen.local_profile


sealed interface LocalProfileSideEffect{
    data object NavigateToAddUser : LocalProfileSideEffect
}