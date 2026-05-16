package com.bruno.ipademo.repositories

import android.content.Context
import com.bruno.ipademo.models.DeleteResult
import com.bruno.ipademo.network.ApiFactory
import com.bruno.ipademo.network.dto.OperationResultRequest
import com.bruno.ipademo.storage.PreferencesManager
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay

object CheckRepository {

    suspend fun performCheck(context: Context) {
        val prefs = PreferencesManager(context)
        val pushEnabled = prefs.isPushEnabled()

        LogRepository.add("Starting check...")
        try {

            val api =
                ApiFactory.create(context)

            val response =
                api.getPendingOperation(pushEnabled)

            val operation =
                response.body()

            if (operation == null) {

                LogRepository.add(
                    "No pending operations"
                )

                return
            }

            when (operation.operation) {

                "DOWNLOAD" -> {

                    EuiccRepository.setDownloading()
                    delay(2000)

                    operation.profile?.let { profile ->

                        val installed = ProfileRepository.installProfile(
                            context,
                            profile
                        )
                        if (installed){
                            LogRepository.add(
                                "Profile installed: ${profile.iccid}"
                            )
                        } else {
                            LogRepository.add(
                                "Profile already exists"
                            )
                        }
                        syncProfiles(context)
                    }
                    EuiccRepository.setIdle()
                }

                "SWITCH" -> {

                    EuiccRepository.setSwitching()
                    delay(2000)
                    operation.iccid?.let {

                        ProfileRepository.switch(
                            context,
                            it
                        )
                        syncProfiles(context)
                    }

                    EuiccRepository.setIdle()
                }

                "DELETE" -> {
                    EuiccRepository.setDeleting()

                    delay(2000)

                    operation.iccid?.let {

                        when(ProfileRepository.delete(
                            context,
                            it
                        )
                        ) {
                            DeleteResult.Success -> {
                                LogRepository.add(
                                    "Profile deleted: ${operation.iccid}"
                                )
                                syncProfiles(context)
                            }
                            DeleteResult.NotFound -> {
                                LogRepository.add(
                                    "Profile not found"
                                )
                            }
                            DeleteResult.ActiveProfile -> {
                                LogRepository.add(
                                    "Cannot delete ACTIVE Profile"
                                )
                            }
                        }
                    }

                    EuiccRepository.setIdle()
                }
            }

            api.sendResult(

                OperationResultRequest(
                    operationId = operation.id,
                    success = true,
                    message = "Success"
                )
            )
            LogRepository.add(
                "Operation completed"
            )

        } catch (e: Exception) {
            if (e is CancellationException) throw e

            EuiccRepository.setError()

            LogRepository.add(
                e.message ?: "Unknown error"
            )
        }
    }

    private suspend fun syncProfiles(context: Context){
        try {
            val api = ApiFactory.create(context)
            api.syncProfiles(
                ProfileRepository.profiles
            )
        } catch (_: Exception){}
    }
}
