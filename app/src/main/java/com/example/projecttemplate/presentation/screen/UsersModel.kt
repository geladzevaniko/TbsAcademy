package com.example.projecttemplate.presentation.screen

data class UsersModel (
    val id : Int,
    val fullName : String,
    val email: String,
    val activationStatus : Int,
    val lastActiveDescription : String,
    val lastActiveEpoch: Long,
    val profileImageUrl : String?
)