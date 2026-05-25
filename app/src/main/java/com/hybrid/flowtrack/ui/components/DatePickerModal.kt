package com.hybrid.flowtrack.ui.components

import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import com.hybrid.flowtrack.core.extensions.toLocalDate
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerModal(
    openDateDialog: Boolean,
    onDateChanged:(LocalDate)->Unit,
    onDismiss:()->Unit,
){
    val dateState = rememberDatePickerState()
    if (openDateDialog){
        DatePickerDialog(
            onDismissRequest = { onDismiss() },
            confirmButton = {
                TextButton(
                    onClick = {
                        val date = dateState.selectedDateMillis
                        date?.let{
                            onDateChanged(it.toLocalDate())
                        }
                        onDismiss()
                    }
                ) {
                    Text(text = "Ok")
                }
            },
            dismissButton = {
                TextButton(onClick = onDismiss) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = dateState)
        }
    }
}