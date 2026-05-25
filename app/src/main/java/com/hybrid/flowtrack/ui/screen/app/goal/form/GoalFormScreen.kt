package com.hybrid.flowtrack.ui.screen.app.goal.form

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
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
import com.hybrid.flowtrack.domain.app.goal.entities.Category
import com.hybrid.flowtrack.ui.components.AppTemplate
import com.hybrid.flowtrack.ui.components.AppTextField
import com.hybrid.flowtrack.ui.components.DatePickerModal
import com.hybrid.flowtrack.ui.components.Dropdown
import com.hybrid.flowtrack.ui.components.Error
import com.hybrid.flowtrack.ui.theme.LocalExtraColors
import kotlinx.coroutines.delay

@Composable
fun GoalFormScreen(
    goalId: Long?,
    backToGoalScreen: () -> Unit,
    goalFormVM: GoalFormVM = hiltViewModel<GoalFormVM>()
) {
    val form by goalFormVM.formUiState.collectAsState()
    val categoryList = Category.entries.map { it.toDropdownOptions() }
    var openDateDialog by rememberSaveable { mutableStateOf(false) }
    var error by remember { mutableStateOf(Error()) }

    LaunchedEffect(Unit) {
        goalId?.let { goalFormVM.setGoalId(it) }
    }

    LaunchedEffect(goalFormVM.eventUiState) {
        goalFormVM.eventUiState.collect { event ->
            when (event) {
                GoalResultEvent.BackToWallet -> {
                    backToGoalScreen()
                }

                is GoalResultEvent.Error -> {
                    error = Error(showError = true, errorMessage = event.errorMessage)
                    delay(300)
                    error = Error()
                }
            }
        }
    }

    AppTemplate(
        error = error
    ) {
        Column {
            AppTextField(
                title = stringResource(R.string.goal_title),
                value = form.goal.title,
                isError = form.goalError.titleError == false,
                enabled = !form.isLoading,
                onValueChange = { goalFormVM.onAction(GoalFormEvent.TitleChanged(it)) },
                placeholder = stringResource(R.string.enter_goal_title),
                bgField = LocalExtraColors.current.appFormBg,
                titleColor = LocalExtraColors.current.appFormLabel,
            )
            AppTextField(
                title = stringResource(R.string.goal_target),
                value = form.goal.target,
                isError = form.goalError.targetError == false,
                enabled = !form.isLoading,
                onValueChange = { goalFormVM.onAction(GoalFormEvent.TargetChanged(it)) },
                placeholder = stringResource(R.string.enter_goal_target),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                bgField = LocalExtraColors.current.appFormBg,
                titleColor = LocalExtraColors.current.appFormLabel,
            )
            AppTextField(
                title = stringResource(R.string.goal_dead_line),
                value = form.goal.deadLine?.toFormat(),
                readOnly = true,
                isError = form.goalError.deadLineError == false,
                enabled = !form.isLoading,
                onValueChange = {},
                placeholder = stringResource(R.string.enter_goal_dead_line),
                bgField = LocalExtraColors.current.appFormBg,
                titleColor = LocalExtraColors.current.appFormLabel,
                secondOnClick = { openDateDialog = true },
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.DateRange,
                        contentDescription = stringResource(R.string.dead_line),
                        tint = LocalExtraColors.current.appFormIcon
                    )
                }
            )
            Dropdown(
                title = stringResource(R.string.tran_category),
                placeholder = stringResource(R.string.select_tran_category),
                selected = form.goal.category,
                onValueChange = { goalFormVM.onAction(GoalFormEvent.CategoryChanged(it)) },
                options = categoryList
            )
            Spacer(modifier = Modifier.weight(1f))
            OutlinedButton(
                onClick = { goalFormVM.onSave() },
                modifier = Modifier
                    .fillMaxWidth(),
                colors = ButtonColors(
                    containerColor = LocalExtraColors.current.appFormEnabled,
                    contentColor = LocalExtraColors.current.appFormEnabled,
                    disabledContainerColor = LocalExtraColors.current.appFormDisabled,
                    disabledContentColor = LocalExtraColors.current.appFormDisabled
                ),
                shape = RoundedCornerShape(50.dp),
                enabled = goalFormVM.canSave() && !form.isLoading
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
        onDateChanged = { goalFormVM.onAction(GoalFormEvent.DeadLineChanged(it)) },
        onDismiss = { openDateDialog = false },
    )

}