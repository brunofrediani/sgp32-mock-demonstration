package com.bruno.ipademo.network.dto

data class OperationResultRequest (
    val operationId: String,
    val success: Boolean,
    val message: String
)
