package com.bruno.ipademo.ui.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.bruno.ipademo.storage.PreferencesManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ToolbarMenu () {
    val context = LocalContext.current

    val prefs = remember { PreferencesManager(context) }

    var expanded by remember {
        mutableStateOf(false)
    }

    var showDialog by remember {
        mutableStateOf(false)
    }
    var ngrokUrl by remember {
        mutableStateOf(prefs.getNgrokUrl())
    }

    TopAppBar(
        title = {
            Text("SGP.32 Mock")
        },
        actions = {
            IconButton(
                onClick = { expanded = true }
            ) {
                Text("i")
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false}
            ) {
                DropdownMenuItem(
                    text = {
                        Text("Settings")
                    },
                    onClick = {
                        expanded = false
                        showDialog = true
                    }
                )
            }
        }
    )
    if (showDialog){

        AlertDialog(
            onDismissRequest = {
                showDialog = false
                               },
            title = {
                Text("Ngrok Url")
            },
            text = {
                OutlinedTextField(
                    value = ngrokUrl,
                    onValueChange = {
                        ngrokUrl = it
                    },
                    label = {
                        Text(
                            "https://xxxx.ngrok-free.app"
                        )
                    }
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        prefs.saveNgrokUrl(
                            ngrokUrl
                        )
                        val wsUrl = prefs.getWebSocketUrl()
                        if (wsUrl.isNotBlank()) {
                            com.bruno.ipademo.network.websocket.WebSocketManager.connect(wsUrl)
                        }
                        showDialog = false
                    }
                ) {
                    Text("Save")
                }
            }
        )
    }
}
