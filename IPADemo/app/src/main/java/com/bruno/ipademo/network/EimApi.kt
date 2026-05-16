package com.bruno.ipademo.network

import com.bruno.ipademo.models.Profile
import com.bruno.ipademo.network.dto.HeartbeatRequest
import com.bruno.ipademo.network.dto.OperationResponse
import com.bruno.ipademo.network.dto.OperationResultRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface EimApi {

    @GET("/pendingOperation")
    suspend fun getPendingOperation(
        @Query("polling")
        polling: Boolean
    ): Response<OperationResponse?>

    @POST("/operationResult")
    suspend fun sendResult(
        @Body body: OperationResultRequest
    ): Response<Unit>

    @POST("/heartbeat")
    suspend fun heartbeat(
        @Body body: HeartbeatRequest
    ): Response<Unit>

    @GET("/profiles")
    suspend fun getProfiles(): Response<List<Profile>>

    @POST("/profiles/sync")
    suspend fun syncProfiles(
        @Body profiles: List<Profile>
    ): Response<Unit>
}
