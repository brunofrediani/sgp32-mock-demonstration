package com.bruno.ipademo.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.bruno.ipademo.models.EuiccState
import com.bruno.ipademo.models.Profile

@Composable
fun StatusCard (
    state: EuiccState,
    eid: String,
    profiles: List<Profile>
) {
    Card (
        modifier = Modifier.fillMaxWidth()
    ) {
        Column (
            modifier = Modifier.padding(16.dp)
        ) {
            Text("EID: $eid")

            Spacer(modifier = Modifier.height(8.dp))

            Text("State: $state")

            Spacer(modifier = Modifier.height(8.dp))

            Text("Profiles: ${profiles.size}")

            profiles.forEach {
                Spacer(modifier = Modifier.height(8.dp))

                Text("${it.operator} (${it.mcc}/${it.mnc})")

                Text("ICCID: ${it.iccid}")

                Text(
                    text = if (it.active) "ACTIVE" else "INACTIVE",
                    color = if (it.active) Color(0xFF31B436) else Color.Gray,
                    fontWeight = if (it.active) FontWeight.Bold else FontWeight.Normal
                )
            }
        }
    }
}
