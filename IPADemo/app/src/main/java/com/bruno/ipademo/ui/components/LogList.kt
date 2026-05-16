package com.bruno.ipademo.ui.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.bruno.ipademo.models.LogEntry

@Composable
fun LogList(
    logs: List<LogEntry>
) {
    LazyColumn (
        modifier = Modifier.fillMaxSize()
    ) {
        items(logs) { log ->
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text =
                        "[${log.timestamp}] ${log.message}"
                )
            }
        }
    }
}
