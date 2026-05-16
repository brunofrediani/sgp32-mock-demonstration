package com.bruno.ipademo.network.dto

import com.bruno.ipademo.models.Profile

data class OperationResponse(
    val id: String,
    val operation: String,
    val activationCode: String?,
    val iccid: String?,
    val profile: Profile?,
)
