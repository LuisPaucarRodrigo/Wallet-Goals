package com.hybrid.flowtrack.ui.screen.auth.login

sealed class LoginFormAction {
    data class UsernameChanged(val username:String): LoginFormAction()
    data class PasswordChanged(val password:String): LoginFormAction()
}