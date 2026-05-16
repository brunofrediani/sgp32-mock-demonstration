package com.bruno.ipademo.repositories

import androidx.compose.runtime.mutableStateListOf
import com.bruno.ipademo.models.LogEntry
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object LogRepository {

    val logs = mutableStateListOf<LogEntry>()

    fun add(message: String){

        val time =
            SimpleDateFormat(
        "HH:mm:ss",
                Locale.getDefault()
            ).format(Date())

        logs.add(
            0,
            LogEntry(
                timestamp = time,
                message = message
            )
        )
    }

    fun clear(){
        logs.clear()
    }
}
