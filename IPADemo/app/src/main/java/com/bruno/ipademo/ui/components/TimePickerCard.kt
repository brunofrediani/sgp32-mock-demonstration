package com.bruno.ipademo.ui.components

import android.app.TimePickerDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import java.util.Calendar

@Composable
fun TimePickerCard (
    selectedTime: String,
    onTimeSelected: (
            Int,
            Int
            ) -> Unit
) {
    val context = LocalContext.current

    val calendar = Calendar.getInstance()

    val dialog =
        TimePickerDialog(
            context,
            { _, hour, minute ->
                onTimeSelected( hour, minute)
            },
            calendar.get(Calendar.HOUR_OF_DAY),
            calendar.get(Calendar.MINUTE),
            true
        )

    Button(
        onClick = { dialog.show() }
    ) {
        Text( selectedTime)
    }
}
