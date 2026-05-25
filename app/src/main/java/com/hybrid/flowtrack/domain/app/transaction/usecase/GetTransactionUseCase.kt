package com.hybrid.flowtrack.domain.app.transaction.usecase

import com.hybrid.flowtrack.domain.app.transaction.entities.RequestOptions
import com.hybrid.flowtrack.domain.app.transaction.entities.Transaction
import com.hybrid.flowtrack.domain.app.transaction.repository.TransactionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class GetTransactionUseCase @Inject constructor(
    private val transactionRepository: TransactionRepository
) {
    operator fun invoke(options: RequestOptions): Flow<List<Transaction>> {
        return transactionRepository.getTransaction(options)
            .flowOn(Dispatchers.IO)
    }
}