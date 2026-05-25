package com.hybrid.flowtrack.domain.auth.entities

import com.hybrid.flowtrack.ui.screen.auth.login.LoginForm
import com.hybrid.flowtrack.ui.screen.auth.register.RegisterForm

data class Auth(
    val id:Long = 0,
    val username: String = "",
    val password: String = "",
)

fun LoginForm.toAuth(): Auth{
    return Auth(
        username = username,
        password = password
    )
}

fun RegisterForm.toAuth(): Auth{
    return Auth(
        username = username,
        password = password
    )
}