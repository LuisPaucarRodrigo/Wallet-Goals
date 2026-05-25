package com.hybrid.flowtrack.ui.screen.app.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.hybrid.flowtrack.ui.components.AppTemplate
import com.hybrid.flowtrack.ui.components.lists.LoadingList
import com.hybrid.flowtrack.ui.components.lists.TransactionListItem

@Composable
fun HistoryScreen(
    goalId: Long? = null,
    historyVM: HistoryVM = hiltViewModel<HistoryVM>()
) {
    val newsListState = rememberLazyListState()
    val transactionList = historyVM.transactions.collectAsLazyPagingItems()

    LaunchedEffect(Unit) {
        historyVM.setGoalId(goalId)
    }

    AppTemplate{
        LazyColumn(
            state = newsListState,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (transactionList.loadState.refresh == LoadState.Loading) {
                item {
                    LoadingList()
                }
            }

            if (transactionList.loadState.refresh is LoadState.Error) {
                item {
                    // UI element for error
                }
            }

            items(count = transactionList.itemCount) { index ->
                val article = transactionList[index]
                when (article) {
                    is HistoryUiState.Month -> {
                        Text(
                            text = article.month
                        )
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 10.dp),
                        )
                    }

                    is HistoryUiState.Transaction -> {
                        TransactionListItem(article.transactionUiState)
                    }

                    null -> Unit
                }
            }

            if (transactionList.loadState.append == LoadState.Loading) {
                item {
                    LoadingList()
                }
            }

            if (transactionList.loadState.append.endOfPaginationReached) {
                item {
                    // UI element for last page
                }
            }
        }
    }

//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(horizontal = 16.dp)
//    ) {
//
//    }
}