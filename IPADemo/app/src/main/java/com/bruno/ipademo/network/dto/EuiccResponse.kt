package com.bruno.ipademo.network.dto

data class EuiccResponse (
    val eid: String,
    val status: String,
    val lastSeen: Long,
    val memoryRemaining: Int,
    val activeProfile: String?
)
