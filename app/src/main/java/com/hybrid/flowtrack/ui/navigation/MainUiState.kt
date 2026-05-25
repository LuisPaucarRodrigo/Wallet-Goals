package com.hybrid.flowtrack.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.TrackChanges
import androidx.compose.ui.graphics.vector.ImageVector
import com.hybrid.flowtrack.R

enum class MainOption(val value: Int) {
    HOME(R.string.wallet_main),
    GOAL(R.string.goals_main),
    SETTING(R.string.settings_main)
}

data class MainItem(
    val icon: ImageVector,
    val iconSelected: ImageVector,
    val title: MainOption,
)

fun MainOption.toMenuItem(): MainItem {
    return when (this) {
        MainOption.HOME -> MainItem(
            Icons.Outlined.Home,
            Icons.Default.Home,
            this
        )

        MainOption.GOAL -> MainItem(
            Icons.Outlined.TrackChanges,
            Icons.Default.TrackChanges,
            this
        )

        MainOption.SETTING -> MainItem(
            Icons.Outlined.Settings,
            Icons.Default.Settings,
            this
        )
    }
}

