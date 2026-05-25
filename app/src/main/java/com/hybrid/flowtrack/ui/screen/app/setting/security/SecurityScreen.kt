package com.hybrid.flowtrack.ui.screen.app.setting.security

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Password
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.hybrid.flowtrack.R
import com.hybrid.flowtrack.ui.screen.app.setting.composable.SettingsItem
import com.hybrid.flowtrack.ui.screen.app.setting.composable.SettingsTemplate

@Composable
fun SecurityScreen(
    goToChangePassword: () -> Unit
) {
    SettingsTemplate(
        title = stringResource(R.string.security)
    ) {
        SettingsItem(
            title = "Change Password",
            subtitle = "Change",
            icon = Icons.Outlined.Password,
            navigateTo = { goToChangePassword() }
        )
    }
}