package com.hybrid.flowtrack.ui.screen.auth.register

data class RegisterFormUiState(
    val login: RegisterForm = RegisterForm(),
    val loginError: RegisterFormError = RegisterFormError(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

data class RegisterForm(
    val username: String = "",
    val password: String = "",
    val confirmPassword: String = "",
)

data class RegisterFormError(
    val usernameError: Boolean? = null,
    val passwordError: Boolean? = null,
    val confirmPasswordError: Boolean? = null,
)