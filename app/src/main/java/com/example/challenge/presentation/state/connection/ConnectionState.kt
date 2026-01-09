package com.example.challenge.presentation.state.connection

import com.example.challenge.presentation.model.connection.Connection

open class ConnectionState(
    val isLoading: Boolean = false,
    val connections: List<Connection> = null,
    val errorMessage: String? = null
)
