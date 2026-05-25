package com.hybrid.flowtrack.ui.screen.app.goal.detail

import com.hybrid.flowtrack.domain.app.goal.entities.Goal
import com.hybrid.flowtrack.ui.components.lists.TransactionUiState

data class GoalDetailsUiState (
    val transactionList: GoalTransactionListUiState = GoalTransactionListUiState(),
    val transactionTotal: GoalTransactionTotal = GoalTransactionTotal(),
    val goal: GoalDetailUiState = GoalDetailUiState()
)

data class GoalTransactionListUiState(
    val transactionList: List<TransactionUiState> = emptyList<TransactionUiState>(),
    val isLoading: Boolean = true
)

data class GoalTransactionTotal(
    val transactionSummary: Float = 0f,
    val isLoading: Boolean = true
)

data class GoalDetailUiState(
    val goalUiState: GoalUiState = GoalUiState(),
    val isLoading: Boolean = true
)

data class GoalUiState(
    val id: Long = 0,
    val title: String = "",
    val target: Float = 0f,
    val deadLine: String = ""
)

fun Goal.toUiState(): GoalUiState {
    return GoalUiState(
        title = title,
        target = target.toFloat(),
        deadLine = deadLine.toString()
    )
}

sealed class GoalDetailResultEvent {
    data class Error(val errorMessage: String) : GoalDetailResultEvent()
}