package com.hybrid.flowtrack.domain.app.transaction.entities

import com.hybrid.flowtrack.R
import java.time.LocalDate
import java.time.LocalDateTime

data class Transaction(
    val id: Long,
    val goalId: Long?,
    val type: TransactionType,
    val amount: Double,
    val category: TransactionCategory?,
    val date: LocalDateTime
)

sealed class RequestOptions {
    data object General : RequestOptions()
    data class ById(val id: Long) : RequestOptions()
}

enum class TransactionType(
    val value: String,
    val valueUi: Int
) {
    DEPOSIT("Deposit", R.string.deposit),
    WITHDRAW("Withdraw", R.string.withdraw)
}

enum class TransactionCategory(
    val value: String,
    val valueUi: Int
) {
    FOOD("Food", R.string.food),
    TRANSPORT("Transport", R.string.transport),
    ENTERTAINMENT("Entertainment", R.string.entertainment),
    SHOPPING("Shopping", R.string.shopping),
    HEALTH("Health", R.string.health),
    EDUCATION("Education", R.string.education),
    SERVICES("Services", R.string.services),
    BUSINESS("Business", R.string.business),
    OTHERS("Others", R.string.others)
}