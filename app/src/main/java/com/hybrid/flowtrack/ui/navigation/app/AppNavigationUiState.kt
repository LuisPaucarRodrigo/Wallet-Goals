package com.hybrid.flowtrack.ui.navigation.app

import com.hybrid.flowtrack.domain.app.setting.entities.Profile

data class ProfileUiState(
    val fullName: String? = null,
)

fun Profile?.toUiState(): ProfileUiState {
    return ProfileUiState(
        fullName = this?.fullName
    )
}