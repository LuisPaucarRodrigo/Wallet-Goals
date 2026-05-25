package com.hybrid.flowtrack.ui.screen.app.setting.security.changePassword

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hybrid.flowtrack.R
import com.hybrid.flowtrack.ui.components.AppTextField
import com.hybrid.flowtrack.ui.components.Error
import com.hybrid.flowtrack.ui.screen.app.setting.composable.SettingsTemplate
import com.hybrid.flowtrack.ui.theme.LocalExtraColors
import kotlinx.coroutines.delay

@Composable
fun ChangePasswordScreen(
    backToSecurity: () -> Unit,
    changePasswordVM: ChangePasswordVM = hiltViewModel<ChangePasswordVM>()
) {
    val form by changePasswordVM.formUiState.collectAsStateWithLifecycle()
    var showCurrentPassword by remember { mutableStateOf(false) }
    var showNewPassword by remember { mutableStateOf(false) }
    var showConfirmNewPassword by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf(Error()) }

    LaunchedEffect(Unit) {
        changePasswordVM.eventUiState.collect { event ->
            when (event) {
                ChangeResultEvent.BackToSecurity -> {
                    backToSecurity()
                }

                is ChangeResultEvent.Error -> {
                    error = Error(showError = true, errorMessage = event.errorMessage)
                    delay(3000)
                    error = Error()
                }
            }
        }
    }

    SettingsTemplate(
        title = stringResource(R.string.update_password),
        error = error
    ) {
        Column {
            AppTextField(
                title = stringResource(R.string.current_password),
                titleColor = LocalExtraColors.current.settingFormLabel,
                value = form.form.currentPassword,
                isError = form.formError.currentPasswordError == true,
                enabled = !form.isLoading,
                bgField = LocalExtraColors.current.settingFormBg,
                onValueChange = {
                    changePasswordVM.onAction(
                        ChangePasswordEvent.ChangeCurrentPassword(
                            it
                        )
                    )
                },
                placeholder = stringResource(R.string.enter_current_password),
                visualTransformation = if (showCurrentPassword) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    Box(
                        modifier = Modifier.clickable(onClick = {
                            showCurrentPassword = !showCurrentPassword
                        }),
                    ) {
                        if (showCurrentPassword) {
                            Icon(
                                imageVector = Icons.Outlined.VisibilityOff,
                                contentDescription = "CurrentPasswordEyeOff"
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Outlined.Visibility,
                                contentDescription = "CurrentPasswordEye"
                            )
                        }
                    }

                }
            )
            AppTextField(
                title = stringResource(R.string.new_password),
                titleColor = LocalExtraColors.current.settingFormLabel,
                value = form.form.newPassword,
                isError = form.formError.newPasswordError == true,
                enabled = !form.isLoading,
                bgField = LocalExtraColors.current.settingFormBg,
                onValueChange = { changePasswordVM.onAction(ChangePasswordEvent.ChangeNewPassword(it)) },
                placeholder = stringResource(R.string.enter_new_password),
                visualTransformation = if (showNewPassword) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    Box(
                        modifier = Modifier.clickable(onClick = {
                            showNewPassword = !showNewPassword
                        }),
                    ) {
                        if (showNewPassword) {
                            Icon(
                                imageVector = Icons.Outlined.VisibilityOff,
                                contentDescription = "NewPasswordEyeOff"
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Outlined.Visibility,
                                contentDescription = "NewPasswordEye"
                            )
                        }
                    }
                }
            )
            AppTextField(
                title = stringResource(R.string.confirm_new_password),
                titleColor = LocalExtraColors.current.settingFormLabel,
                value = form.form.confirmNewPassword,
                isError = form.formError.confirmNewPasswordError == true,
                enabled = !form.isLoading,
                bgField = LocalExtraColors.current.settingFormBg,
                onValueChange = {
                    changePasswordVM.onAction(
                        ChangePasswordEvent.ChangeConfirmNewPassword(
                            it
                        )
                    )
                },
                placeholder = stringResource(R.string.enter_confirm_new_password),
                visualTransformation = if (showConfirmNewPassword) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    Box(
                        modifier = Modifier.clickable(onClick = {
                            showConfirmNewPassword = !showConfirmNewPassword
                        }),
                    ) {
                        if (showConfirmNewPassword) {
                            Icon(
                                imageVector = Icons.Outlined.VisibilityOff,
                                contentDescription = "ConfirmNewPasswordEyeOff"
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Outlined.Visibility,
                                contentDescription = "ConfirmNewPasswordEye"
                            )
                        }
                    }
                }
            )
            Spacer(modifier = Modifier.weight(1f))
            OutlinedButton(
                onClick = { changePasswordVM.onSave() },
                modifier = Modifier
                    .fillMaxWidth(),
                colors = ButtonColors(
                    containerColor = LocalExtraColors.current.settingFormEnabled,
                    contentColor = LocalExtraColors.current.settingFormEnabled,
                    disabledContainerColor = LocalExtraColors.current.settingFormDisabled,
                    disabledContentColor = LocalExtraColors.current.settingFormDisabled
                ),
                shape = RoundedCornerShape(50.dp),
                enabled = changePasswordVM.canSave() && !form.isLoading
            ) {
                Text(
                    text = stringResource(R.string.confirm),
                    color = Color.White,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(5.dp)
                )
            }
        }
    }
}