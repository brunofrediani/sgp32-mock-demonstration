package com.bruno.ipademo

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bruno.ipademo.models.WebSocketEvent
import com.bruno.ipademo.network.websocket.WebSocketManager
import com.bruno.ipademo.repositories.LogRepository
import com.bruno.ipademo.services.PollingForegroundService
import com.bruno.ipademo.storage.PreferencesManager
import com.bruno.ipademo.ui.screens.HomeScreen
import com.bruno.ipademo.ui.theme.IPADemoTheme
import com.bruno.ipademo.viewmodel.HomeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val prefs = PreferencesManager(this)
        val intent = Intent(this, PollingForegroundService::class.java)
        startForegroundService(intent)

        setContent {
            IPADemoTheme {
                val vm: HomeViewModel = viewModel()

                LaunchedEffect(Unit) {
                    val currentUrl = prefs.getWebSocketUrl()
                    if (currentUrl.isNotBlank()) {
                        WebSocketManager.connect(currentUrl)
                    }
                }

                LaunchedEffect(Unit) {
                    WebSocketManager.events.collect {
                        when (it) {
                            WebSocketEvent.NewOperation -> {
                                if (vm.pushEnabled) {
                                    vm.checkEim()
                                }
                            }
                        }
                    }
                }
                HomeScreen(vm)
            }
        }
    }
}
