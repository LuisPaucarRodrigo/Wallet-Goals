package com.hybrid.flowtrack.ui.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import java.time.LocalTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimePickerModal(
    openTimeDialog: Boolean,
    onTimeChanged: (LocalTime) -> Unit,
    onDismiss: () -> Unit,
) {
    val timeState = rememberTimePickerState(is24Hour = true)
    if (openTimeDialog) {
        AlertDialog(
            onDismissRequest = onDismiss,
            dismissButton = {
                TextButton(onClick = { onDismiss() }) {
                    Text("Dismiss")
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val time = LocalTime.of(
                        timeState.hour,
                        timeState.minute
                    )
                    onTimeChanged(time)
                    onDismiss()
                }) {
                    Text("OK")
                }
            },
            text = {
                TimePicker(
                    state = timeState
                )
            }
        )
    }
}