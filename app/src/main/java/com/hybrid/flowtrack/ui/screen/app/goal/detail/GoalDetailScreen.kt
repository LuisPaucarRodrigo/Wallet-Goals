package com.hybrid.flowtrack.ui.screen.app.goal.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.hybrid.flowtrack.ui.components.AppTemplate
import com.hybrid.flowtrack.ui.components.DonutChart
import com.hybrid.flowtrack.ui.components.lists.TransactionListItem
import com.hybrid.flowtrack.ui.screen.app.wallet.WalletTransaction
import com.hybrid.flowtrack.ui.theme.LocalExtraColors

@Composable
fun GoalDetailScreen(
    goalId: Long,
    goToHistoryScreen: (Long) -> Unit,
    goalDetailVM: GoalDetailVM = hiltViewModel<GoalDetailVM>()
) {
    val uiState by goalDetailVM.uiState.collectAsState()

    LaunchedEffect(Unit) {
        goalDetailVM.setGoalId(goalId)
    }

    AppTemplate {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                when {
                    uiState.goal.isLoading -> {}
                    else -> {
                        DonutChart(
                            size = 200.dp,
                            target = uiState.goal.goalUiState.target,
                            save = uiState.transactionTotal.transactionSummary
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                GoalCard(
                    modifier = Modifier.weight(1f),
                    title = "Save",
                    value = "${uiState.transactionTotal.transactionSummary}"
                )
                Spacer(modifier = Modifier.width(5.dp))
                GoalCard(
                    modifier = Modifier.weight(1f),
                    title = "Target",
                    value = "${uiState.goal.goalUiState.target}"
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            WalletTransaction(
                modifier = Modifier.weight(1f),
                itemList = uiState.transactionList.transactionList,
                isLoading = uiState.transactionList.isLoading,
                itemContent = { TransactionListItem(it) },
                goToHistoryScreen = {
                    goToHistoryScreen(goalId)
                                    },
            )
        }
    }
}

@Composable
fun GoalCard(
    modifier: Modifier,
    title: String,
    value: String
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(15.dp))
            .background(LocalExtraColors.current.appCardBg)
            .padding(10.dp)
    ) {
        Text(
            text = title
        )
        Spacer(modifier = Modifier.height(5.dp))
        Text(
            text = "S/ $value"
        )
    }
}

