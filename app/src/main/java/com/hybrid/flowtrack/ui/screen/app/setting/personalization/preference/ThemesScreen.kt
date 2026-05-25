package com.hybrid.flowtrack.ui.screen.app.setting.personalization.preference

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.hybrid.flowtrack.R
import com.hybrid.flowtrack.domain.app.setting.entities.Theme
import com.hybrid.flowtrack.ui.screen.app.setting.composable.SettingsTemplate
import com.hybrid.flowtrack.ui.theme.LocalExtraColors
import kotlin.enums.enumEntries

@Composable
fun ThemesScreen(
    preferencesVM: PreferencesVM = hiltViewModel<PreferencesVM>()
){
    val themesList = enumEntries<Theme>()
    val form by preferencesVM.formUiState.collectAsState()

    SettingsTemplate(
        title = stringResource(R.string.themes),
        description = stringResource(R.string.description_theme)
    ) {
        Column {
            themesList.forEach {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = it == form.preference.themes,
                        onClick = { preferencesVM.onAction(PreferenceFormAction.ThemesChanged(it)) }
                    )
                    Text(
                        text = it.value,
                        color = LocalExtraColors.current.settingText
                    )
                }
            }
        }
    }
}