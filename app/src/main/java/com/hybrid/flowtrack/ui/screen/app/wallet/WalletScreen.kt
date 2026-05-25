package com.hybrid.flowtrack.ui.screen.app.wallet

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.hybrid.flowtrack.R
import com.hybrid.flowtrack.ui.components.Error
import com.hybrid.flowtrack.ui.components.AppTemplate
import com.hybrid.flowtrack.ui.components.lists.LazyColumnTemplate
import com.hybrid.flowtrack.ui.components.lists.TransactionListItem
import com.hybrid.flowtrack.ui.theme.LocalExtraColors
import kotlinx.coroutines.delay

@Composable
fun WalletScreen(
    goToHistoryScreen: (Long?) -> Unit,
    goToTransactionFormScreen: (Long?) -> Unit,
    walletVM: WalletVM = hiltViewModel<WalletVM>()
) {
    val uiState by walletVM.uiState.collectAsState()
    var error by remember { mutableStateOf(Error()) }

    LaunchedEffect(walletVM.eventUiState) {
        walletVM.eventUiState.collect { event ->
            when (event) {
                is WalletResultEvent.Error -> {
                    error = Error(showError = true, errorMessage = event.errorMessage)
                    delay(2000)
                    error = Error()
                }
            }
        }
    }

    AppTemplate(
        error = error,
    ) {
        Column {
            WalletCard(
                transactionTotal = uiState.transactionTotal
            )
            Spacer(modifier = Modifier.height(10.dp))
            WalletTransaction(
                modifier = Modifier.weight(1f),
                itemList = uiState.transactionList.transactionList,
                isLoading = uiState.transactionList.isLoading,
                itemContent = { TransactionListItem(it) },
                goToHistoryScreen = { goToHistoryScreen(null) },
            )
            Spacer(modifier = Modifier.height(10.dp))
            Button(
                onClick = { goToTransactionFormScreen(null) },
                shape = RoundedCornerShape(13.dp),
                colors = ButtonColors(
                    containerColor = LocalExtraColors.current.walletCardBg,
                    contentColor = LocalExtraColors.current.walletCardBg,
                    disabledContainerColor = LocalExtraColors.current.walletCardBg,
                    disabledContentColor = LocalExtraColors.current.walletCardBg
                ),
                modifier = Modifier
                    .fillMaxWidth(),
            ) {
                Text(
                    text = stringResource(R.string.add),
                    color = LocalExtraColors.current.settingFormButton,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(5.dp)
                )
            }
        }
    }
}

@Composable
fun <T> WalletTransaction(
    modifier: Modifier,
    itemList: List<T>,
    isLoading: Boolean,
    goToHistoryScreen: () -> Unit,
    itemContent: @Composable (T) -> Unit
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(LocalExtraColors.current.appCardBg)
            .fillMaxWidth()
            .padding(16.dp)

    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.transaction_history),
                color = LocalExtraColors.current.appCardTitle,
                fontWeight = FontWeight.Bold
            )
            TextButton(
                onClick = { goToHistoryScreen() },
            ) {
                Text(
                    text = stringResource(R.string.view_all),
                    color = LocalExtraColors.current.appCardTitle,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        LazyColumnTemplate(
            itemList = itemList,
            isLoading = isLoading,
            itemContent = { itemContent(it) }
        )
    }
}

@Composable
fun WalletCard(
    transactionTotal: TransactionTotal,
) {
    var showAmount by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .size(200.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(LocalExtraColors.current.walletCardBg)
            .padding(16.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        )
        {
            Icon(
                imageVector = Icons.Default.MonetizationOn,
                contentDescription = "Home",
                tint = LocalExtraColors.current.walletCardText
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Total",
                    color = LocalExtraColors.current.walletCardText,
                )
                Spacer(modifier = Modifier.height(5.dp))
                when {
                    transactionTotal.isLoading -> {
                        Text(text = "Loading...")
                    }

                    else -> {
                        Text(
                            text = if (showAmount) "S/ ${transactionTotal.transactionSummary}" else "S/ ******",
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 35.sp
                        )
                    }
                }
            }
            Icon(
                modifier = Modifier.clickable(onClick = { showAmount = !showAmount }),
                imageVector = if (showAmount) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                contentDescription = if (showAmount) "VisibilityOff" else "Visibility",
                tint = LocalExtraColors.current.walletCardText
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        Row(
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.goal_exp),
                    color = LocalExtraColors.current.walletCardText,
                )
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = stringResource(R.string.goal_indefinite),
                    color = LocalExtraColors.current.walletCardText,
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.goal_name),
                    color = LocalExtraColors.current.walletCardText,
                )
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = stringResource(R.string.goal_piggy_bank),
                    color = LocalExtraColors.current.walletCardText,
                )
            }
        }
    }
}

