package com.bruno.ipademo.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.bruno.ipademo.ui.components.LogList
import com.bruno.ipademo.ui.components.StatusCard
import com.bruno.ipademo.ui.components.TimePickerCard
import com.bruno.ipademo.ui.components.ToolbarMenu
import com.bruno.ipademo.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    vm: HomeViewModel
) {
    val context = LocalContext.current
    Scaffold(

        topBar = {
            ToolbarMenu()
        }

    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)

        ) {

            StatusCard(
                state = vm.euiccState.value,
                eid = vm.eid,
                profiles = vm.profiles
            )

            Spacer(
                modifier =
                    Modifier.height(16.dp)
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ){
                LogList(
                    logs = vm.logs
                )
            }

            Spacer(
                modifier =
                    Modifier.height(16.dp)
            )

            TimePickerCard(

                selectedTime =
                    vm.selectedTime,

                onTimeSelected = { hour, minute ->

                    vm.updateTime(hour,minute)
                }
            )

            Spacer(
                modifier =
                    Modifier.height(16.dp)
            )
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ){
                Text("Realtime Push")
                Switch(
                    checked = vm.pushEnabled,
                    onCheckedChange = {
                        vm.updatePushEnabled(it)
                    }
                )
            }

            Row(
                horizontalArrangement =
                    Arrangement.spacedBy(8.dp)
            ){
                Button(

                    onClick = {
                        vm.scheduleDailyPolling()
                    }

                ) {

                    Text("Save Polling time")
                }
                Button(
                    onClick = {
                        vm.checkEim()
                    }
                ) {
                    Text("Check Now")
                }
                Button(
                    onClick = {
                        vm.clearLogs()
                    }
                ) {
                    Text("Clear")
                }
            }

        }
    }
}
