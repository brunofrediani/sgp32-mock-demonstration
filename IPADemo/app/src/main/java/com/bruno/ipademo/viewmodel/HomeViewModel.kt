package com.bruno.ipademo.viewmodel

import android.app.Application
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.bruno.ipademo.network.ApiFactory
import com.bruno.ipademo.network.dto.HeartbeatRequest
import com.bruno.ipademo.repositories.CheckRepository
import com.bruno.ipademo.repositories.EuiccRepository
import com.bruno.ipademo.repositories.LogRepository
import com.bruno.ipademo.repositories.ProfileRepository
import com.bruno.ipademo.scheduler.CheckScheduler
import com.bruno.ipademo.storage.PreferencesManager
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class HomeViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val context =
        getApplication<Application>()

    private val prefs =
        PreferencesManager(context)

    val euiccState =
        EuiccRepository.state

    val logs =
        LogRepository.logs

    val eid =
        EuiccRepository.eid

    var selectedHour by mutableIntStateOf(
        prefs.getPollingHour()
    )

    var selectedMinute by mutableIntStateOf(
        prefs.getPollingMinute()
    )

    var pushEnabled by mutableStateOf(
        prefs.isPushEnabled()
    )
        private set

    fun updatePushEnabled(enabled: Boolean){
        pushEnabled = enabled
        prefs.savePushEnabled(enabled)

        if (enabled) {
            LogRepository.add("Realtime push enabled")
        } else {
            LogRepository.add("Realtime push disabled")

        }
    }
    val selectedTime: String
        get() = "%02d:%02d".format(
            selectedHour,
            selectedMinute
        )

    init {
        ProfileRepository.load(context)
        //startHeartbeatLoop()
        LogRepository.add(
            "Profiles loaded"
        )
        viewModelScope.launch {

            delay(2000)

            syncProfiles()

            startHeartbeatLoop()
        }
    }

    fun updateTime(
        hour: Int,
        minute: Int
    ) {

        selectedHour = hour
        selectedMinute = minute

        prefs.savePollingHour(hour)
        prefs.savePollingMinute(minute)

        LogRepository.add(
            "Polling time updated"
        )
    }

    suspend fun performCheck() {
        CheckRepository.performCheck(context)
    }

    fun checkEim(){

        viewModelScope.launch {
            performCheck()
        }
    }
    suspend fun sendHeartbeat(){
        try {
            val api = ApiFactory.create(context)

            api.heartbeat(
                HeartbeatRequest(
                    eid = eid,
                    status = euiccState.value.toString(),
                    timestamp = System.currentTimeMillis()
                )
            )
        } catch (_: Exception){}
    }

    fun scheduleDailyPolling(){
        prefs.savePollingTime(
            selectedHour,
            selectedMinute
        )

        CheckScheduler.scheduleDaily(
            context,
            selectedHour,
            selectedMinute
        )

        LogRepository.add(
            "Polling scheduled" +
            " for $selectedTime"
        )
    }

    fun clearLogs(){
        LogRepository.clear()
    }

    val profiles = ProfileRepository.profiles
    private fun startHeartbeatLoop() {

        viewModelScope.launch {
            syncProfiles()
            while (true) {
                sendHeartbeat()
                delay(15000)
            }
        }
    }

    private suspend fun syncProfiles(){
        try {
            Log.d(
                "SYNC",
                "profiles=${profiles.size}"
            )
            val api = ApiFactory.create(context)
            val response = api.syncProfiles(profiles)
            Log.d(
                "SYNC",
                "code=${response.code()}"
            )
        } catch (e:Exception){
            e.printStackTrace()

        }
    }
}
