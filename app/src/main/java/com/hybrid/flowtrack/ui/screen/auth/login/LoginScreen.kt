package com.hybrid.flowtrack.ui.screen.auth.login

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hybrid.flowtrack.ui.components.ErrorNotify
import com.hybrid.flowtrack.ui.components.Error
import com.hybrid.flowtrack.ui.theme.BackgroundAuth
import com.hybrid.flowtrack.ui.theme.ButtonAuth
import com.hybrid.flowtrack.ui.theme.ClickableTextAuth
import com.hybrid.flowtrack.ui.theme.DisabledButtonAuth
import com.hybrid.flowtrack.ui.theme.IconAuth
import com.hybrid.flowtrack.ui.theme.TextAuth
import com.hybrid.flowtrack.ui.theme.TextButtonAuth
import com.hybrid.flowtrack.ui.theme.TitleAuth
import kotlinx.coroutines.delay

@Composable
fun LoginScreen(
    loginVM: LoginVM = hiltViewModel<LoginVM>(),
    goToRegisterScreen: () -> Unit,
    successfulLogin: () -> Unit
) {
    val session by loginVM.uiState.collectAsStateWithLifecycle()
    val form by loginVM.formUiState.collectAsStateWithLifecycle()
    var showPassword by remember { mutableStateOf<Boolean>(false) }
    var error by remember { mutableStateOf(Error()) }
    val formError = form.loginError

    LaunchedEffect(Unit) {
        loginVM.eventUiState.collect { event ->
            when (event) {
                is AuthUiEvent.ShowError -> {
                    error = Error(showError = true, errorMessage = event.errorMessage)
                    delay(3000)
                    error = Error()
                }

                AuthUiEvent.SuccessfulAuth -> { successfulLogin() }
            }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .background(BackgroundAuth)
                .fillMaxSize()
                .padding(horizontal = 15.dp)
                .padding(top = 50.dp)
        ) {
            Column {
                Text(
                    text = "Log in",
                    fontWeight = FontWeight.Bold,
                    fontSize = 30.sp,
                    color = TitleAuth
                )
                Spacer(modifier = Modifier.padding(vertical = 5.dp))
                Text(
                    text = "Welcome back! Please enter your details.",
                    color = TextAuth,
                    fontSize = 16.sp
                )
            }
            Spacer(modifier = Modifier.padding(vertical = 15.dp))
            OutlinedTextField(
                value = form.login.username,
                onValueChange = { loginVM.onAction(LoginFormAction.UsernameChanged(it)) },
                label = { Text(text = "Username") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Person,
                        contentDescription = "Person",
                        tint = IconAuth
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(13.dp),
                singleLine = true,
                enabled = !form.isLoading,
                isError = formError.usernameError == false,
                textStyle = TextStyle(color = Color.Black)
            )
            Spacer(modifier = Modifier.padding(vertical = 5.dp))
            OutlinedTextField(
                value = form.login.password,
                onValueChange = { loginVM.onAction(LoginFormAction.PasswordChanged(it)) },
                label = { Text(text = "Password") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Lock,
                        contentDescription = "Password",
                        tint = IconAuth
                    )
                },
                trailingIcon = {
                    IconButton(
                        onClick = { showPassword = !showPassword }
                    ) {
                        if (showPassword) {
                            Icon(
                                imageVector = Icons.Outlined.VisibilityOff,
                                contentDescription = "EyeOff",
                                tint = IconAuth
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Outlined.Visibility,
                                contentDescription = "Eye",
                                tint = IconAuth
                            )
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(13.dp),
                singleLine = true,
                enabled = !form.isLoading,
                isError = formError.passwordError == false,
                visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                textStyle = TextStyle(color = Color.Black)
            )
            Spacer(modifier = Modifier.padding(vertical = 20.dp))
            OutlinedButton(
                onClick = { loginVM.onSave() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonColors(
                    containerColor = ButtonAuth,
                    contentColor = ButtonAuth,
                    disabledContainerColor = DisabledButtonAuth,
                    disabledContentColor = DisabledButtonAuth
                ),
                shape = RoundedCornerShape(13.dp),
                enabled = loginVM.canSave() && !form.isLoading
            ) {
                Text(
                    text = "Log In",
                    color = TextButtonAuth,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(5.dp)
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            if (session.hasAccount == false) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 30.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "¿Don't have an account? ",
                        color = TextAuth
                    )
                    Text(
                        text = "Sign up",
                        color = ClickableTextAuth,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable(
                            onClick = { goToRegisterScreen() }
                        )
                    )
                }
            }
        }
        ErrorNotify(error)
    }
}