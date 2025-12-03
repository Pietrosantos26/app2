package com.example.app_n2.util

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject
import javax.inject.Singleton

enum class NetworkType {
    WIFI,
    MOBILE,
    NONE
}

data class ConnectivityState(
    val isConnected: Boolean,
    val networkType: NetworkType
)

@Singleton
class ConnectivityManager @Inject constructor(
    private val context: Context
) {
    private val connectivityManager =
        context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

    fun getCurrentConnectivityState(): ConnectivityState {
        val network = connectivityManager.activeNetwork ?: return ConnectivityState(false, NetworkType.NONE)
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return ConnectivityState(false, NetworkType.NONE)

        return when {
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> {
                ConnectivityState(true, NetworkType.WIFI)
            }
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> {
                ConnectivityState(true, NetworkType.MOBILE)
            }
            else -> ConnectivityState(false, NetworkType.NONE)
        }
    }

    fun observeConnectivity(): Flow<ConnectivityState> = callbackFlow {
        val callback = object : ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: Network) {
                val state = getCurrentConnectivityState()
                trySend(state)
            }

            override fun onLost(network: Network) {
                trySend(ConnectivityState(false, NetworkType.NONE))
            }

            override fun onCapabilitiesChanged(
                network: Network,
                networkCapabilities: NetworkCapabilities
            ) {
                val state = getCurrentConnectivityState()
                trySend(state)
            }
        }

        val request = NetworkRequest.Builder()
            .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
            .build()

        connectivityManager.registerNetworkCallback(request, callback)

        // Enviar estado inicial
        trySend(getCurrentConnectivityState())

        awaitClose {
            connectivityManager.unregisterNetworkCallback(callback)
        }
    }

    fun isConnected(): Boolean = getCurrentConnectivityState().isConnected
}

