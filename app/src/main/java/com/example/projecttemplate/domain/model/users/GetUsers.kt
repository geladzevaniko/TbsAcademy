package com.example.projecttemplate.domain.model.users

data class GetUsers (
    val id : Int,
    val email: String,
    val firstName: String,
    val lastName: String,
    val avatar: String
)