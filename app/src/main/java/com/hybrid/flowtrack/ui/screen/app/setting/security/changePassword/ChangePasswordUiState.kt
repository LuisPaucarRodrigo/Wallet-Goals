package com.hybrid.flowtrack.ui.screen.app.setting.security.changePassword

import com.hybrid.flowtrack.domain.auth.entities.ChangePassword

data class ChangePasswordUiState(
    val form: ChangePasswordForm = ChangePasswordForm(),
    val formError: ChangePasswordError = ChangePasswordError(),
    val isLoading: Boolean = false
)

data class ChangePasswordForm(
    val currentPassword: String = "",
    val newPassword: String = "",
    val confirmNewPassword: String = ""
)

data class ChangePasswordError(
    val currentPasswordError: Boolean? = null,
    val newPasswordError: Boolean? = null,
    val confirmNewPasswordError: Boolean? = null
)

sealed class ChangePasswordEvent() {
    data class ChangeCurrentPassword(val currentPassword: String) : ChangePasswordEvent()
    data class ChangeNewPassword(val newPassword: String) : ChangePasswordEvent()
    data class ChangeConfirmNewPassword(val confirmNewPassword: String) : ChangePasswordEvent()
}

sealed class ChangeResultEvent() {
    data class Error(val errorMessage: String) : ChangeResultEvent()
    data object BackToSecurity : ChangeResultEvent()
}

fun ChangePasswordForm.toDomain(): ChangePassword{
    return ChangePassword(
        currentPassword = currentPassword,
        newPassword = newPassword
    )
}