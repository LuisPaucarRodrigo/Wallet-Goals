package com.hybrid.flowtrack.ui.screen.app.setting.personalization.preference

import com.hybrid.flowtrack.domain.app.setting.entities.Theme

sealed class PreferenceFormAction {
    data class ThemesChanged(val theme: Theme): PreferenceFormAction()
}