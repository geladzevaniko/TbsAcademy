package com.example.projecttemplate.data.remote.models.users

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class UsersDto(
    val page: Int,
    @SerialName("per_page")
    val perPage: Int,
    val total: Int,
    @SerialName("total_pages")
    val totalPages: Int,
    val data: List<UsersModelDto>
){
    @Serializable
    data class UsersModelDto (
        val id : Int,
        val email: String,
        @SerialName("first_name")
        val firstName: String,
        @SerialName("last_name")
        val lastName: String,
        val avatar: String
    )
}

