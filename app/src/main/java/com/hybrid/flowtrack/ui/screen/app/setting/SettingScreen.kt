package com.hybrid.flowtrack.ui.screen.app.setting

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Output
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.hybrid.flowtrack.R
import com.hybrid.flowtrack.ui.screen.app.setting.composable.SettingsItem
import com.hybrid.flowtrack.ui.screen.app.setting.composable.SettingsTemplate

@Composable
fun SettingScreen(
    goToProfile: () -> Unit,
    goToSecurity: () -> Unit,
    goToPersonalization: () -> Unit,
    settingVM: SettingVM = hiltViewModel<SettingVM>()
) {
    SettingsTemplate {
        SettingsItem(
            title = stringResource(R.string.profile),
            icon = Icons.Outlined.Person,
            navigateTo = { goToProfile() }
        )
        Spacer(modifier = Modifier.padding(5.dp))
        SettingsItem(
            title = stringResource(R.string.security),
            subtitle = stringResource(R.string.description_security),
            icon = Icons.Outlined.Security,
            navigateTo = { goToSecurity() }
        )
        Spacer(modifier = Modifier.padding(5.dp))
        SettingsItem(
            title = stringResource(R.string.personalization),
            subtitle = stringResource(R.string.description_personalization),
            icon = Icons.Outlined.Settings,
            navigateTo = { goToPersonalization() }
        )
        Spacer(modifier = Modifier.padding(5.dp))
        SettingsItem(
            title = stringResource(R.string.logout),
            subtitle = stringResource(R.string.description_logout),
            icon = Icons.Outlined.Output,
            navigateTo = { settingVM.onLogout() }
        )
    }
}



