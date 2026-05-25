package com.hybrid.flowtrack.data.setting

import com.hybrid.flowtrack.domain.app.setting.entities.Theme
import com.hybrid.flowtrack.domain.app.setting.entities.UserSettings

data class SettingPreference(
    val theme: Theme
)

fun UserSettings.toSettingPreference(): SettingPreference{
    return SettingPreference(
        theme = theme
    )
}