package com.hybrid.flowtrack.ui.navigation.wallet

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.ui.graphics.vector.ImageVector
import com.hybrid.flowtrack.R
import com.hybrid.flowtrack.ui.navigation.Routes

enum class WalletOption(val value: Int) {
    HOME(R.string.wallet_main),
    HISTORY(R.string.transaction_history)
}

data class WalletItem(
    val icon: ImageVector,
    val iconSelected: ImageVector,
    val title: WalletOption,
    val route: Routes
)

fun WalletOption.toWalletItem(): WalletItem {
    return when (this) {
        WalletOption.HOME -> WalletItem(
            Icons.Outlined.Home,
            Icons.Default.Home,
            this,
            Routes.App.Wallet.Wallet
        )


        WalletOption.HISTORY -> WalletItem(
            Icons.Outlined.History,
            Icons.Default.History,
            this,
            Routes.App.Wallet.History
        )
    }
}