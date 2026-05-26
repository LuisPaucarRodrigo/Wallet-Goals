package com.hybrid.flowtrack.ui.screen.auth.register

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
import androidx.compose.runtime.collectAsState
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
import com.hybrid.flowtrack.ui.components.Error
import com.hybrid.flowtrack.ui.components.ErrorNotify
import com.hybrid.flowtrack.ui.screen.auth.login.AuthUiEvent
import com.hybrid.flowtrack.ui.theme.BackgroundAuth
import com.hybrid.flowtrack.ui.theme.ButtonAuth
import com.hybrid.flowtrack.ui.theme.ClickableTextAuth
import com.hybrid.flowtrack.ui.theme.DisabledButtonAuth
import com.hybrid.flowtrack.ui.theme.TextAuth
import com.hybrid.flowtrack.ui.theme.TextButtonAuth
import com.hybrid.flowtrack.ui.theme.TitleAuth
import kotlinx.coroutines.delay

@Composable
fun RegisterScreen(
    registerVM: RegisterVM = hiltViewModel<RegisterVM>(),
    backToLoginScreen:() -> Unit,
    successfulRegister: () -> Unit
){
    val form by registerVM.formUiState.collectAsState()
    val canSave = registerVM.canSave()
    var showPassword by remember { mutableStateOf(false) }
    var showConfirmPassword by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf(Error()) }

    LaunchedEffect(Unit) {
        registerVM.eventUiState.collect { event ->
            when(event){
                is AuthUiEvent.ShowError -> {
                    error = Error( showError = true, errorMessage = event.errorMessage )
                    delay(3000)
                    error = Error()
                }

                AuthUiEvent.SuccessfulAuth -> { successfulRegister() }
            }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ){
        Column(modifier = Modifier
            .background(BackgroundAuth)
            .fillMaxSize()
            .padding(horizontal = 15.dp)
            .padding(top = 50.dp)
        ) {
            Column {
                Text(
                    text = "Create an account",
                    fontWeight = FontWeight.Bold,
                    fontSize = 30.sp,
                    color = TitleAuth,
                )
                Spacer(modifier = Modifier.padding(vertical = 5.dp))
                Text(
                    text = "Welcome! Please enter your details.",
                    color = TextAuth,
                    fontSize = 16.sp
                )
            }
            Spacer(modifier = Modifier.padding(vertical = 15.dp))
            OutlinedTextField(
                value = form.login.username,
                onValueChange = { registerVM.onAction(RegisterFormAction.UsernameChanged(it)) },
                label = {Text(text="Username")},
                leadingIcon = {
                    Icon(imageVector = Icons.Outlined.Person, contentDescription = "Person")
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(13.dp),
                singleLine = true,
                enabled = !form.isLoading,
                textStyle = TextStyle(color = Color.Black)
            )

            OutlinedTextField(
                value = form.login.password,
                onValueChange = { registerVM.onAction(RegisterFormAction.PasswordChanged(it)) },
                label = {Text(text="Password")},
                leadingIcon = {
                    Icon(imageVector = Icons.Outlined.Lock, contentDescription = "Password")
                },
                trailingIcon = {
                    IconButton(
                        onClick = { showPassword = !showPassword }
                    ) {
                        if (showPassword) {
                            Icon(
                                imageVector = Icons.Outlined.VisibilityOff,
                                contentDescription = "EyeOff"
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Outlined.Visibility,
                                contentDescription = "Eye"
                            )
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(13.dp),
                singleLine = true,
                enabled = !form.isLoading,
                isError = form.loginError.passwordError == false,
                visualTransformation = if(showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                textStyle = TextStyle(color = Color.Black)
            )

            OutlinedTextField(
                value = form.login.confirmPassword,
                onValueChange = { registerVM.onAction(RegisterFormAction.ConfirmPasswordChanged(it)) },
                label = {Text(text="Confirm Password")},
                leadingIcon = {
                    Icon(imageVector = Icons.Outlined.Lock, contentDescription = "Password")
                },
                trailingIcon = {
                    IconButton(
                        onClick = { showConfirmPassword = !showConfirmPassword }
                    ) {
                        if (showConfirmPassword) {
                            Icon(
                                imageVector = Icons.Outlined.VisibilityOff,
                                contentDescription = "EyeOff"
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Outlined.Visibility,
                                contentDescription = "Eye"
                            )
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(13.dp),
                singleLine = true,
                enabled = !form.isLoading,
                isError = form.loginError.confirmPasswordError == false,
                visualTransformation = if(showConfirmPassword) VisualTransformation.None else PasswordVisualTransformation(),
                textStyle = TextStyle(color = Color.Black)
            )
            Spacer(modifier = Modifier.padding(vertical = 15.dp))
            OutlinedButton(
                onClick = { registerVM.onSave() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonColors(
                    containerColor = ButtonAuth,
                    contentColor = ButtonAuth,
                    disabledContainerColor = DisabledButtonAuth,
                    disabledContentColor = DisabledButtonAuth
                ),
                enabled = canSave && !form.isLoading
            ) {
                Text(
                    text = "Sign Up",
                    color = TextButtonAuth
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 30.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "¿Already have an account? ",
                    color = TextAuth
                )
                Text(
                    text = "Log in",
                    color = ClickableTextAuth,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable(
                        onClick = { backToLoginScreen() }
                    )
                )
            }
        }
    }
    ErrorNotify(error)
}