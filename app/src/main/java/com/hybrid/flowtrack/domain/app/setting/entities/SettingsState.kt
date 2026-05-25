package com.hybrid.flowtrack.domain.app.setting.entities

import com.hybrid.flowtrack.data.setting.SettingPreference
import com.hybrid.flowtrack.ui.screen.app.setting.personalization.preference.PreferenceForm

enum class Theme(val value: String) {
    DEFAULT("Default"),
    LIGHT("Light"),
    DARK("Dark")
}

data class UserSettings(
    val theme: Theme
)

fun PreferenceForm.toUserSetting(): UserSettings {
    return UserSettings(
        theme = themes,
    )
}

fun SettingPreference.toUserSetting(): UserSettings {
    return UserSettings(
        theme = theme
    )
}

fun String?.toTheme(): Theme {
    return when (this) {
        Theme.DARK.name -> Theme.DARK
        Theme.LIGHT.name -> Theme.LIGHT
        else -> Theme.DEFAULT
    }
}