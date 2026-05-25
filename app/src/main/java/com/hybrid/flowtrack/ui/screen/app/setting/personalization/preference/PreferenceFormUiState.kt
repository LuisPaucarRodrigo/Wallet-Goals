package com.hybrid.flowtrack.ui.screen.app.setting.personalization.preference

import com.hybrid.flowtrack.domain.app.setting.entities.Theme
import com.hybrid.flowtrack.domain.app.setting.entities.UserSettings


data class PreferenceFormUiState(
    val preference: PreferenceForm = PreferenceForm(),
    val isLoading: Boolean = false
)

data class PreferenceForm(
    val themes: Theme =  Theme.DEFAULT
)

fun UserSettings.toPreferenceForm(): PreferenceForm{
    return PreferenceForm(
        themes = theme
    )
}