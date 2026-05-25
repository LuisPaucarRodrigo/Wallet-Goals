package com.hybrid.flowtrack.ui.screen.app.setting.personalization

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.InvertColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.hybrid.flowtrack.R
import com.hybrid.flowtrack.ui.screen.app.setting.composable.SettingsItem
import com.hybrid.flowtrack.ui.screen.app.setting.composable.SettingsTemplate

@Composable
fun PersonalizationScreen(
    goToThemes:()->Unit
){
    SettingsTemplate(
        title = stringResource(R.string.personalization),
        description = stringResource(R.string.description_personalization)
    ) {
        SettingsItem(
            title = stringResource(R.string.themes),
            icon = Icons.Outlined.InvertColors,
            navigateTo = { goToThemes() }
        )
    }
}