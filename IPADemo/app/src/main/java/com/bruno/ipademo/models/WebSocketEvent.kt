package com.bruno.ipademo.models

sealed class WebSocketEvent {

    data object NewOperation: WebSocketEvent()
}
