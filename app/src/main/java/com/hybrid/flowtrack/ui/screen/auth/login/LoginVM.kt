package com.hybrid.flowtrack.ui.screen.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.auth.entities.toAuth
import com.hybrid.flowtrack.domain.auth.usecase.VerifyAuthUseCase
import com.hybrid.flowtrack.domain.auth.validate.ValidateRequiredUseCase
import com.hybrid.flowtrack.domain.session.usecase.GetSessionStatesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class AuthUiEvent() {
    data class ShowError(val errorMessage: String) : AuthUiEvent()
    data object SuccessfulAuth : AuthUiEvent()
}

@HiltViewModel
class LoginVM @Inject constructor(
    private val getSessionStatesUseCase: GetSessionStatesUseCase,
    private val validateRequiredUseCase: ValidateRequiredUseCase,
    private val verifyAuthUseCase: VerifyAuthUseCase
) : ViewModel() {

    private val _uiState: MutableStateFlow<SessionUiState> = MutableStateFlow(SessionUiState())
    val uiState: StateFlow<SessionUiState> get() = _uiState

    private val _formUiState: MutableStateFlow<LoginFormUiState> =
        MutableStateFlow(LoginFormUiState())
    val formUiState: StateFlow<LoginFormUiState> get() = _formUiState

    private val _eventUiState: MutableSharedFlow<AuthUiEvent> = MutableSharedFlow()
    val eventUiState: SharedFlow<AuthUiEvent> get() = _eventUiState

    init {
        getSessionState()
    }

    fun getSessionState() {
        viewModelScope.launch {
            getSessionStatesUseCase().collect { result ->
                _uiState.update {
                    it.copy(
                        isLoggedIn = result.isLoggedIn,
                        hasAccount = result.hasAccount
                    )
                }
            }
        }
    }

    fun canSave(): Boolean {
        val form = formUiState.value.loginError
        return form.passwordError == true && form.usernameError == true
    }

    fun onAction(action: LoginFormAction) {
        when (action) {
            is LoginFormAction.PasswordChanged -> {
                val data = action.password
                val error = validateRequiredUseCase(data)
                _formUiState.update {
                    it.copy(
                        login = it.login.copy(password = data),
                        loginError = it.loginError.copy(passwordError = error)
                    )
                }
            }

            is LoginFormAction.UsernameChanged -> {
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
            val data = formUiState.value.login.toAuth()
            val result = verifyAuthUseCase(data)
            when (result) {
                is Result.Error -> {
                    _eventUiState.emit(AuthUiEvent.ShowError(result.errorMessage))
                }

                is Result.Success<*> -> {
                    _eventUiState.emit(AuthUiEvent.SuccessfulAuth)
                }
            }
        }
    }
}