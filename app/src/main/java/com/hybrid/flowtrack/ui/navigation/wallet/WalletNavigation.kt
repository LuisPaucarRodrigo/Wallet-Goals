package com.hybrid.flowtrack.ui.navigation.wallet

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.hybrid.flowtrack.ui.navigation.Routes
import com.hybrid.flowtrack.ui.screen.app.history.HistoryScreen
import com.hybrid.flowtrack.ui.screen.app.transactionForm.TransactionFormScreen
import com.hybrid.flowtrack.ui.screen.app.wallet.WalletScreen

@Composable
fun WalletNavigation() {
    val listItem = WalletOption.entries.map { it.toWalletItem() }
    var title: WalletOption by remember { mutableStateOf(listItem[0].title) }
    val backStack = rememberNavBackStack(Routes.App.Wallet.Wallet)
    NavDisplay(
        backStack = backStack,
        onBack = { if (backStack.size > 1) backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            title = WalletOption.HOME
            entry<Routes.App.Wallet.Wallet> {
                WalletScreen(
                    goToHistoryScreen = { backStack.add(Routes.App.Wallet.History) },
                    goToTransactionFormScreen = {
                        backStack.add(
                            Routes.App.Wallet.TransactionForm
                        )
                    }
                )
            }
            entry<Routes.App.Wallet.History> {
                title = WalletOption.HISTORY
                HistoryScreen(
                    goalId = null
                )
            }
            entry<Routes.App.Wallet.TransactionForm> {
                TransactionFormScreen(
                    goalId = null,
                    backToWallet = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}
