package com.example.projecttemplate.domain.use_case

import com.example.projecttemplate.data.network.NetworkMonitor
import javax.inject.Inject

class NetworkStatusUseCase  @Inject constructor(
    private val monitor: NetworkMonitor
) {
    operator fun invoke() = monitor.isOnline
}