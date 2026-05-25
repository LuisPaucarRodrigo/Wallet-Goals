package com.hybrid.flowtrack.ui.screen.auth.register

sealed class RegisterFormAction {
    data class UsernameChanged(val username:String): RegisterFormAction()
    data class PasswordChanged(val password:String): RegisterFormAction()
    data class ConfirmPasswordChanged(val confirmPassword:String): RegisterFormAction()
}