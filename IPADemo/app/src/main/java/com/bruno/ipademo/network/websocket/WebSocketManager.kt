package com.bruno.ipademo.network.websocket

import android.util.Log
import com.bruno.ipademo.models.WebSocketEvent
import com.bruno.ipademo.repositories.LogRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import java.util.concurrent.TimeUnit

object WebSocketManager {

    private val client = OkHttpClient.Builder()
        .pingInterval(30, TimeUnit.SECONDS)
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(0, TimeUnit.SECONDS)
        .build()

    private var socket: WebSocket? = null
    private val _events = MutableSharedFlow<WebSocketEvent>()
    val events = _events.asSharedFlow()

    private val _status = MutableStateFlow("Disconnected")
    val status = _status.asStateFlow()

    private var currentUrl: String? = null
    private var isConnecting = false

    fun connect(
        url: String,
        onMessage: ((String) -> Unit)? = null
    ) {
        if (url.isBlank()) return

        // If already connected to the same URL, do nothing
        if (socket != null && currentUrl == url) return

        // If connected to a different URL, disconnect first
        if (socket != null && currentUrl != url) {
            disconnect()
        }

        if (isConnecting) return

        currentUrl = url
        isConnecting = true

        val request = Request.Builder()
            .url(url)
            .build()

        socket = client.newWebSocket(
            request,
            object : WebSocketListener() {
                override fun onOpen(webSocket: WebSocket, response: Response) {
                    isConnecting = false
                    _status.value = "Connected"
                    Log.d("WS", "CONNECTED WS")
                    LogRepository.add("WS: Connected")
                }

                override fun onMessage(
                    webSocket: WebSocket,
                    text: String
                ) {
                    Log.d("WS", "Message received: $text")
                    LogRepository.add("WS: $text")
                    if (text.contains("NEW_OPERATION")) {
                        CoroutineScope(
                            Dispatchers.IO
                        ).launch {
                            _events.emit(WebSocketEvent.NewOperation)
                        }
                    }
                    onMessage?.invoke(text)
                }

                override fun onFailure(
                    webSocket: WebSocket,
                    t: Throwable,
                    response: Response?
                ) {
                    isConnecting = false
                    _status.value = "Error: ${t.message}"
                    Log.e("WS", "WS Error: ${t.message}")
                    LogRepository.add("WS Error: ${t.message}")
                    onMessage?.invoke("WS Error: ${t.message}")
                    this@WebSocketManager.socket = null

                    CoroutineScope(Dispatchers.IO)
                        .launch {
                            delay(5000)
                            currentUrl?.let {
                                if (socket == null) {
                                    _status.value = "Retrying..."
                                    connect(it, onMessage)
                                }
                            }
                        }
                }

                override fun onClosed(
                    webSocket: WebSocket,
                    code: Int,
                    reason: String
                ) {
                    isConnecting = false
                    _status.value = "Closed"
                    this@WebSocketManager.socket = null
                    Log.d("WS", "onClosedCode: $code | onClosedReason: $reason")
                    LogRepository.add("WS: Closed")
                }
            }
        )
    }

    fun disconnect() {
        socket?.close(1000, "User disconnect")
        socket = null
        isConnecting = false
        _status.value = "Disconnected"
    }

    fun sendMessage(text: String) {
        socket?.send(text)
    }
}
