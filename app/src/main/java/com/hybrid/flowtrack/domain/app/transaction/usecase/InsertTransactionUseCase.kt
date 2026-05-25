package com.hybrid.flowtrack.domain.app.transaction.usecase

import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.transaction.repository.TransactionRepository
import com.hybrid.flowtrack.domain.app.transaction.entities.Transaction
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class InsertTransactionUseCase @Inject constructor(
    private val transactionRepository: TransactionRepository
) {
    suspend operator fun invoke(transaction: Transaction): Result<Unit>{
        return withContext(Dispatchers.IO) {
            transactionRepository.insertTransaction(transaction)
        }
    }
}