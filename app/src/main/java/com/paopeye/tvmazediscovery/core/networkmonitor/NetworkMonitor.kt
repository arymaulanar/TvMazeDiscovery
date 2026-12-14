package com.paopeye.tvmazediscovery.core.networkmonitor

import kotlinx.coroutines.flow.Flow

interface NetworkMonitor {
    val isOnline: Flow<Boolean>
}