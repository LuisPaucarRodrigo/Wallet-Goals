package com.hybrid.flowtrack.domain.app.transaction.usecase

import androidx.paging.PagingData
import com.hybrid.flowtrack.domain.app.transaction.entities.RequestOptions
import com.hybrid.flowtrack.domain.app.transaction.repository.TransactionRepository
import com.hybrid.flowtrack.domain.app.transaction.entities.Transaction
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class GetTransactionPagingUseCase @Inject constructor(
    private val transactionRepository: TransactionRepository
) {
    operator fun invoke(options: RequestOptions): Flow<PagingData<Transaction>> {
        return transactionRepository.getTransactionPaging(options)
            .flowOn(Dispatchers.IO)
    }
}