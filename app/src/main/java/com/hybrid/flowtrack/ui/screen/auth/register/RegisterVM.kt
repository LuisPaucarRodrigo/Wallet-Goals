package com.hybrid.flowtrack.ui.screen.auth.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.auth.entities.toAuth
import com.hybrid.flowtrack.domain.auth.usecase.InsertAuthUseCase
import com.hybrid.flowtrack.domain.auth.validate.ValidatePasswordUseCase
import com.hybrid.flowtrack.domain.auth.validate.ValidateRequiredUseCase
import com.hybrid.flowtrack.ui.screen.auth.login.AuthUiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterVM @Inject constructor(
    private val validateRequiredUseCase: ValidateRequiredUseCase,
    private val validatePasswordUseCase: ValidatePasswordUseCase,
    private val insertAuthUseCase: InsertAuthUseCase
) : ViewModel() {

    private val _formUiState: MutableStateFlow<RegisterFormUiState> =
        MutableStateFlow(RegisterFormUiState())
    val formUiState: StateFlow<RegisterFormUiState> get() = _formUiState

    private val _eventUiState: MutableSharedFlow<AuthUiEvent> = MutableSharedFlow()
    val eventUiState: SharedFlow<AuthUiEvent> get() = _eventUiState

    fun canSave(): Boolean {
        val form = formUiState.value.loginError
        return form.usernameError == true && form.passwordError == true && form.confirmPasswordError == true
    }

    fun onAction(action: RegisterFormAction) {
        when (action) {
            is RegisterFormAction.ConfirmPasswordChanged -> {
                val data = action.confirmPassword
                val form = formUiState.value.login
                val error = validatePasswordUseCase(form.password, data)
                _formUiState.update {
                    it.copy(
                        login = it.login.copy(confirmPassword = data),
                        loginError = it.loginError.copy(
                            passwordError = error,
                            confirmPasswordError = error
                        )
                    )
                }
            }

            is RegisterFormAction.PasswordChanged -> {
                val data = action.password
                val form = formUiState.value.login
                val error = validatePasswordUseCase(data, form.confirmPassword)
                _formUiState.update {
                    it.copy(
                        login = it.login.copy(password = data),
                        loginError = it.loginError.copy(
                            passwordError = error,
                            confirmPasswordError = error
                        )
                    )
                }
            }

            is RegisterFormAction.UsernameChanged -> {
                val data = action.username
                val error = validateRequiredUseCase(data)
                _formUiState.update {
                    it.copy(
                        login = it.login.copy(username = data),
                        loginError = it.loginError.copy(usernameError = error)
                    )
                }
            }
        }
    }

    fun onSave() {
        viewModelScope.launch {
            val auth = formUiState.value.login.toAuth()
            val result = insertAuthUseCase(auth)
            when (result) {
                is Result.Error -> {
                    _eventUiState.emit(AuthUiEvent.ShowError(result.errorMessage))
                }

                is Result.Success -> {
                    _eventUiState.emit(AuthUiEvent.SuccessfulAuth)
                }
            }
        }
    }
}