package com.hybrid.flowtrack.ui.screen.app.setting.security.changePassword

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.share.validate.ValidateBasicTextUseCase
import com.hybrid.flowtrack.domain.auth.usecase.UpdatePasswordUseCase
import com.hybrid.flowtrack.domain.auth.validate.ValidatePasswordUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChangePasswordVM @Inject constructor(
    private val validateBasicTextUseCase: ValidateBasicTextUseCase,
    private val passwordUseCase: ValidatePasswordUseCase,
    private val updatePasswordUseCase: UpdatePasswordUseCase
) : ViewModel() {
    private val _formUiState: MutableStateFlow<ChangePasswordUiState> =
        MutableStateFlow(ChangePasswordUiState())
    val formUiState: StateFlow<ChangePasswordUiState> get() = _formUiState

    private val _eventUiState: MutableSharedFlow<ChangeResultEvent> = MutableSharedFlow()
    val eventUiState: SharedFlow<ChangeResultEvent> get() = _eventUiState

    fun onAction(action: ChangePasswordEvent) {
        when (action) {
            is ChangePasswordEvent.ChangeConfirmNewPassword -> {
                val data = action.confirmNewPassword
                val form = formUiState.value.form
                val error = !passwordUseCase(form.newPassword, data)
                _formUiState.update {
                    it.copy(
                        form = it.form.copy(confirmNewPassword = data),
                        formError = it.formError.copy(
                            confirmNewPasswordError = error,
                            newPasswordError = error
                        )
                    )
                }
            }

            is ChangePasswordEvent.ChangeCurrentPassword -> {
                val data = action.currentPassword
                val error = !validateBasicTextUseCase(data)
                _formUiState.update {
                    it.copy(
                        form = it.form.copy(currentPassword = data),
                        formError = it.formError.copy(currentPasswordError = error)
                    )
                }
            }

            is ChangePasswordEvent.ChangeNewPassword -> {
                val data = action.newPassword
                val form = formUiState.value.form
                val error = !passwordUseCase(data, form.confirmNewPassword)
                _formUiState.update {
                    it.copy(
                        form = it.form.copy(newPassword = data),
                        formError = it.formError.copy(
                            confirmNewPasswordError = error,
                            newPasswordError = error
                        )
                    )
                }
            }
        }
    }

    fun onSave() {
        viewModelScope.launch {
            val data = formUiState.value.form.toDomain()
            val result = updatePasswordUseCase(data)
            when (result) {
                is Result.Error -> {
                    _eventUiState.emit(ChangeResultEvent.Error(result.errorMessage))
                }

                is Result.Success<*> -> {
                    _eventUiState.emit(ChangeResultEvent.BackToSecurity)
                }
            }
        }
    }

    fun canSave(): Boolean {
        val error = formUiState.value.formError
        return error.newPasswordError == false && error.currentPasswordError == false &&
                error.confirmNewPasswordError == false
    }
}