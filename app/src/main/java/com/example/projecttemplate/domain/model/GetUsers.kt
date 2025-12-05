package com.example.projecttemplate.domain.model

data class GetUsers (
    val id : Int,
    val fullName : String,
    val email: String,
    val activationStatus : Int,
    val lastActiveDescription : String,
    val lastActiveEpoch: Long,
    val profileImageUrl : String?
)