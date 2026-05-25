package com.hybrid.flowtrack.ui.screen.auth.login

data class LoginFormUiState(
    val login: LoginForm = LoginForm(),
    val loginError: LoginFormError = LoginFormError(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

data class LoginForm(
    val username: String = "",
    val password: String = "",
)

data class LoginFormError(
    val usernameError: Boolean? = null,
    val passwordError: Boolean? = null,
)

data class SessionUiState(
    val isLoggedIn: Boolean? = null,
    val hasAccount: Boolean? = null
)

