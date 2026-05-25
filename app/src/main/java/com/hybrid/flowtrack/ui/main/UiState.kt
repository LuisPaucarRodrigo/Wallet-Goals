package com.hybrid.flowtrack.ui.main

import com.hybrid.flowtrack.domain.app.setting.entities.Theme

data class UiState(
    val theme: Theme = Theme.DEFAULT,
)