package com.hybrid.flowtrack.ui.screen.app.history

import com.hybrid.flowtrack.ui.components.lists.TransactionUiState

data class FormSearchUiState(
    val search: String = ""
)

sealed class HistoryUiState {
    data class Month(val month: String) : HistoryUiState()
    data class Transaction(val transactionUiState: TransactionUiState) : HistoryUiState()
}