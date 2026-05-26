package com.hybrid.flowtrack.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.hybrid.flowtrack.ui.screen.auth.login.LoginScreen
import com.hybrid.flowtrack.ui.screen.auth.register.RegisterScreen
import com.hybrid.flowtrack.ui.theme.LocalExtraColors

@Composable
fun AuthNavigation() {
    val backStack = rememberNavBackStack(Routes.Auth.Login)

    NavDisplay(
        backStack = backStack,
        onBack = { if (backStack.size > 1) backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<Routes.Auth.Login> {
                LoginScreen(
                    goToRegisterScreen = { backStack[backStack.lastIndex] = Routes.Auth.Register },
                    successfulLogin = { backStack.clear() }
                )
            }
            entry<Routes.Auth.Register> {
                RegisterScreen(
                    backToLoginScreen = { backStack[backStack.lastIndex] = Routes.Auth.Login },
                    successfulRegister = { backStack.clear() }
                )
            }
        },
        modifier = Modifier.background(LocalExtraColors.current.appBg)
    )
}