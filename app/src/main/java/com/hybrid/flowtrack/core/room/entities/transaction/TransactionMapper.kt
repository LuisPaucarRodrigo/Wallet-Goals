package com.hybrid.flowtrack.core.room.entities.transaction

import com.hybrid.flowtrack.core.extensions.toLocalDateTime
import com.hybrid.flowtrack.core.extensions.toLong
import com.hybrid.flowtrack.domain.app.transaction.entities.Transaction

fun Transaction.toTransactionEntity(): TransactionEntity {
    return TransactionEntity(
        id = id,
        goalId = goalId,
        type = type,
        amount = amount,
        category = category,
        date = date.toLong()
    )
}

fun TransactionEntity.toTransaction(): Transaction {
    return Transaction(
        id = id,
        goalId = goalId,
        type = type,
        amount = amount,
        category = category,
        date = date.toLocalDateTime()
    )
}