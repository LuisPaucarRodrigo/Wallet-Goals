package com.hybrid.flowtrack.ui.screen.app.transactionForm

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.ElectricalServices
import androidx.compose.material.icons.outlined.EmojiTransportation
import androidx.compose.material.icons.outlined.Fastfood
import androidx.compose.material.icons.outlined.HealthAndSafety
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.Stars
import androidx.compose.runtime.Composable
import com.hybrid.flowtrack.domain.app.transaction.entities.Transaction
import com.hybrid.flowtrack.domain.app.transaction.entities.TransactionCategory
import com.hybrid.flowtrack.domain.app.transaction.entities.TransactionType
import com.hybrid.flowtrack.ui.components.DropdownOptions
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

data class TransactionFormUiState(
    val transactionForm: TransactionForm = TransactionForm(),
    val transactionFormError: TransactionFormError = TransactionFormError(),
    val isLoading: Boolean = false
)

data class TransactionForm(
    val id: Long = 0,
    val goalId: Long? = null,
    val type: TransactionType? = null,
    val amount: String = "",
    val category: TransactionCategory? = null,
    val date: LocalDate = LocalDate.now(),
    val time: LocalTime = LocalTime.now()
)

data class TransactionFormError(
    val typeError: Boolean? = null,
    val amountError: Boolean? = null,
    val categoryError: Boolean? = null,
    val dateError: Boolean? = true,
    val timeError: Boolean? = true

)

sealed class TransactionUiEvent() {
    data class TypeChanged(val type: TransactionType) : TransactionUiEvent()
    data class AmountChanged(val amount: String) : TransactionUiEvent()
    data class CategoryChanged(val category: TransactionCategory) : TransactionUiEvent()
    data class DateChanged(val date: LocalDate) : TransactionUiEvent()
    data class TimeChanged(val time: LocalTime) : TransactionUiEvent()
}

sealed class TransactionResultEvent {
    data class Error(val errorMessage: String) : TransactionResultEvent()
    data object BackToWallet : TransactionResultEvent()
}

fun TransactionForm.toDomain(): Transaction {
    return Transaction(
        id = id,
        goalId = goalId,
        type = requireNotNull(type),
        amount = amount.toDouble(),
        category = category,
        date = LocalDateTime.of(date, time)
    )
}

fun TransactionType.toDropdownOptions(): DropdownOptions<TransactionType> {
    return DropdownOptions(value = this, label = this.valueUi)
}

@Composable
fun TransactionCategory.toDropdownOptions(): DropdownOptions<TransactionCategory> {
    return when (this) {
        TransactionCategory.FOOD -> DropdownOptions(
            value = this,
            label = this.valueUi,
            icon = Icons.Outlined.Fastfood
        )

        TransactionCategory.TRANSPORT -> DropdownOptions(
            value = this,
            label = this.valueUi,
            icon = Icons.Outlined.EmojiTransportation
        )

        TransactionCategory.ENTERTAINMENT -> DropdownOptions(
            value = this,
            label = this.valueUi,
            icon = Icons.Outlined.Stars
        )

        TransactionCategory.SHOPPING -> DropdownOptions(
            value = this,
            label = this.valueUi,
            icon = Icons.Outlined.ShoppingBag
        )

        TransactionCategory.HEALTH -> DropdownOptions(
            value = this,
            label = this.valueUi,
            icon = Icons.Outlined.HealthAndSafety
        )

        TransactionCategory.EDUCATION -> DropdownOptions(
            value = this,
            label = this.valueUi,
            icon = Icons.Outlined.School
        )

        TransactionCategory.SERVICES -> DropdownOptions(
            value = this,
            label = this.valueUi,
            icon = Icons.Outlined.ElectricalServices
        )

        TransactionCategory.BUSINESS -> DropdownOptions(
            value = this,
            label = this.valueUi,
            icon = Icons.Outlined.Business
        )

        TransactionCategory.OTHERS -> DropdownOptions(
            value = this,
            label = this.valueUi,
            icon = Icons.Outlined.Quiz
        )
    }
}
