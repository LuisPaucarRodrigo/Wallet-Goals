package com.hybrid.flowtrack.ui.components.lists

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.hybrid.flowtrack.core.extensions.toFormat
import com.hybrid.flowtrack.domain.app.transaction.entities.Transaction
import com.hybrid.flowtrack.domain.app.transaction.entities.TransactionCategory
import com.hybrid.flowtrack.domain.app.transaction.entities.TransactionType
import com.hybrid.flowtrack.ui.theme.LocalExtraColors
import java.time.LocalDate
import java.time.LocalTime

@Composable
fun TransactionListItem(
    transaction: TransactionUiState
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Column {
            Text(
                text = transaction.date.toFormat(),
                color = LocalExtraColors.current.appCardSubText
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = transaction.time.toFormat(),
                color = LocalExtraColors.current.appCardSubText
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        Column(
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = if (transaction.type == TransactionType.DEPOSIT) "S/ ${transaction.amount}" else "-S/ ${transaction.amount}",
                color = LocalExtraColors.current.appCardText
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = stringResource(transaction.type.valueUi),
                color = if (transaction.type == TransactionType.DEPOSIT) LocalExtraColors.current.transactionTypeText else Color.Red
            )
        }
    }
}

data class TransactionUiState(
    val category: TransactionCategory?,
    val date: LocalDate,
    val time: LocalTime,
    val amount: String,
    val type: TransactionType,
)

fun Transaction.toUiState(): TransactionUiState {
    return TransactionUiState(
        category = category,
        date = date.toLocalDate(),
        time = date.toLocalTime(),
        amount = amount.toString(),
        type = type,
    )
}