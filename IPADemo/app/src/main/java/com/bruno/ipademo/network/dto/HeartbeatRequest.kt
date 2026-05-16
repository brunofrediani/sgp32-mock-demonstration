package com.bruno.ipademo.network.dto

data class HeartbeatRequest (
    val eid: String,
    val status: String,
    val timestamp: Long
)
