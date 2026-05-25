package com.hybrid.flowtrack.ui.screen.app.transactionForm

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.hybrid.flowtrack.R
import com.hybrid.flowtrack.core.extensions.toFormat
import com.hybrid.flowtrack.domain.app.transaction.entities.TransactionCategory
import com.hybrid.flowtrack.domain.app.transaction.entities.TransactionType
import com.hybrid.flowtrack.ui.components.AppTemplate
import com.hybrid.flowtrack.ui.components.AppTextField
import com.hybrid.flowtrack.ui.components.DatePickerModal
import com.hybrid.flowtrack.ui.components.Dropdown
import com.hybrid.flowtrack.ui.components.Error
import com.hybrid.flowtrack.ui.components.TimePickerModal
import com.hybrid.flowtrack.ui.theme.LocalExtraColors
import kotlinx.coroutines.delay

@Composable
fun TransactionFormScreen(
    goalId: Long? = null,
    backToWallet: () -> Unit,
    transactionFormVM: TransactionFormVM = hiltViewModel<TransactionFormVM>()
) {
    val form by transactionFormVM.formUiState.collectAsState()
    var error by remember { mutableStateOf(Error()) }
    val categoryList = TransactionCategory.entries.map { it.toDropdownOptions() }
    val transactionTypeList = TransactionType.entries.map { it.toDropdownOptions() }
    var openDateDialog by rememberSaveable { mutableStateOf(false) }
    var openTimeDialog by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        transactionFormVM.onUpdate(
            goalId = goalId
        )
    }

    LaunchedEffect(transactionFormVM.eventUiState) {
        transactionFormVM.eventUiState.collect { event ->
            when (event) {
                TransactionResultEvent.BackToWallet -> {
                    backToWallet()
                }

                is TransactionResultEvent.Error -> {
                    error = Error(showError = true, errorMessage = event.errorMessage)
                    delay(2000)
                    error = Error()
                }
            }
        }
    }

    AppTemplate(
        error = error,
    ) {
        Column {
            Dropdown(
                title = stringResource(R.string.tran_type),
                placeholder = stringResource(R.string.select_tran_type),
                selected = form.transactionForm.type,
                onValueChange = { transactionFormVM.onAction(TransactionUiEvent.TypeChanged(it)) },
                options = transactionTypeList
            )

            AppTextField(
                title = stringResource(R.string.tran_amount),
                value = form.transactionForm.amount,
                isError = form.transactionFormError.amountError == false,
                enabled = !form.isLoading,
                onValueChange = { transactionFormVM.onAction(TransactionUiEvent.AmountChanged(it)) },
                placeholder = stringResource(R.string.enter_tran_amount),
                bgField = LocalExtraColors.current.appFormBg,
                titleColor = LocalExtraColors.current.appFormLabel,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            AppTextField(
                title = stringResource(R.string.tran_date),
                value = form.transactionForm.date.toFormat(),
                isError = form.transactionFormError.dateError == false,
                enabled = !form.isLoading,
                onValueChange = { },
                readOnly = true,
                placeholder = stringResource(R.string.enter_tran_date),
                bgField = LocalExtraColors.current.appFormBg,
                titleColor = LocalExtraColors.current.appFormLabel,
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.DateRange,
                        contentDescription = stringResource(R.string.tran_date),
                        tint = LocalExtraColors.current.appFormIcon
                    )
                },
                secondOnClick = { openDateDialog = true }
            )
            AppTextField(
                title = stringResource(R.string.tran_time),
                value = form.transactionForm.time.toFormat(),
                isError = form.transactionFormError.timeError == false,
                enabled = !form.isLoading,
                onValueChange = { },
                readOnly = true,
                placeholder = stringResource(R.string.enter_tran_time),
                bgField = LocalExtraColors.current.appFormBg,
                titleColor = LocalExtraColors.current.appFormLabel,
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.AccessTime,
                        contentDescription = stringResource(R.string.tran_time),
                        tint = LocalExtraColors.current.appFormIcon
                    )
                },
                secondOnClick = { openTimeDialog = true }
            )
            if (goalId == null && form.transactionForm.type == TransactionType.WITHDRAW) {
                Dropdown(
                    title = stringResource(R.string.tran_category),
                    placeholder = stringResource(R.string.select_tran_category),
                    selected = form.transactionForm.category,
                    onValueChange = {
                        transactionFormVM.onAction(
                            TransactionUiEvent.CategoryChanged(
                                it
                            )
                        )
                    },
                    options = categoryList
                )
            }

            Spacer(modifier = Modifier.weight(1f))
            OutlinedButton(
                onClick = { transactionFormVM.onSave() },
                modifier = Modifier
                    .fillMaxWidth(),
                colors = ButtonColors(
                    containerColor = LocalExtraColors.current.appFormEnabled,
                    contentColor = LocalExtraColors.current.appFormEnabled,
                    disabledContainerColor = LocalExtraColors.current.appFormDisabled,
                    disabledContentColor = LocalExtraColors.current.appFormDisabled
                ),
                shape = RoundedCornerShape(50.dp),
                enabled = transactionFormVM.canSave() && !form.isLoading
            ) {
                Text(
                    text = stringResource(R.string.confirm),
                    color = Color.White,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(5.dp)
                )
            }
            Spacer(modifier = Modifier.height(50.dp))
        }
    }
    DatePickerModal(
        openDateDialog = openDateDialog,
        onDateChanged = { transactionFormVM.onAction(TransactionUiEvent.DateChanged(it)) },
        onDismiss = { openDateDialog = false },
    )

    TimePickerModal(
        openTimeDialog = openTimeDialog,
        onTimeChanged = { transactionFormVM.onAction(TransactionUiEvent.TimeChanged(it)) },
        onDismiss = { openTimeDialog = false }
    )
}