package com.hybrid.flowtrack.ui.screen.app.wallet

import com.hybrid.flowtrack.ui.components.lists.TransactionUiState

data class WalletUiState(
    val transactionList: TransactionListUiState = TransactionListUiState(),
    val transactionTotal: TransactionTotal = TransactionTotal()
)

data class TransactionListUiState(
    val transactionList: List<TransactionUiState> = emptyList<TransactionUiState>(),
    val isLoading: Boolean = true
)

data class TransactionTotal(
    val transactionSummary: Double = 0.0,
    val isLoading: Boolean = true
)

sealed class WalletResultEvent {
    data class Error(val errorMessage: String) : WalletResultEvent()
}