package com.example.projecttemplate.data.network

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.InetSocketAddress
import java.net.Socket


object InternetChecker {
    suspend fun hasRealInternet(): Boolean {
        return try {
            withContext(Dispatchers.IO) {
                val socket = Socket()
                socket.connect(InetSocketAddress("8.8.8.8", 53), 1500)
                socket.close()
                true
            }
        } catch (e: Exception) {
            false
        }
    }
}