package com.hybrid.flowtrack.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.hybrid.flowtrack.ui.screen.app.setting.SettingScreen
import com.hybrid.flowtrack.ui.screen.app.setting.personalization.PersonalizationScreen
import com.hybrid.flowtrack.ui.screen.app.setting.personalization.preference.ThemesScreen
import com.hybrid.flowtrack.ui.screen.app.setting.profile.ProfileScreen
import com.hybrid.flowtrack.ui.screen.app.setting.security.SecurityScreen
import com.hybrid.flowtrack.ui.screen.app.setting.security.changePassword.ChangePasswordScreen

@Composable
fun SettingNavigation() {
    val backStack = rememberNavBackStack(Routes.App.Setting.Settings)
    NavDisplay(
        backStack = backStack,
        onBack = { if (backStack.size > 1) backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<Routes.App.Setting.Settings> {
                SettingScreen(
                    goToProfile = { backStack.add(Routes.App.Setting.Profile) },
                    goToSecurity = { backStack.add(Routes.App.Setting.Security) },
                    goToPersonalization = { backStack.add(Routes.App.Setting.Personalization) }
                )
            }
            entry<Routes.App.Setting.Profile> {
                ProfileScreen(
                    backToSetting = { backStack.removeLastOrNull() }
                )
            }
            entry<Routes.App.Setting.Personalization> {
                PersonalizationScreen(
                    goToThemes = { backStack.add(Routes.App.Setting.Themes) }
                )
            }
            entry<Routes.App.Setting.Themes> {
                ThemesScreen()
            }
            entry<Routes.App.Setting.ChangePassword> {
                ChangePasswordScreen(
                    backToSecurity = { backStack.removeLastOrNull() }
                )
            }
            entry<Routes.App.Setting.Security> {
                SecurityScreen(
                    goToChangePassword = { backStack.add(Routes.App.Setting.ChangePassword) }
                )
            }
        }
    )
}