package com.example.projecttemplate.presentation.screen.local_profile

sealed class LocalProfileEvent {
    data object ClearUserData : LocalProfileEvent()
}