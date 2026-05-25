package com.hybrid.flowtrack.domain.app.transaction.repository

import androidx.paging.PagingData
import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.transaction.entities.RequestOptions
import com.hybrid.flowtrack.domain.app.transaction.entities.Transaction
import kotlinx.coroutines.flow.Flow

interface TransactionRepository {
    fun getTotalByGoal(options: RequestOptions): Flow<Result<Double>>
    fun getTransaction(options: RequestOptions): Flow<List<Transaction>>
    fun getTransactionPaging(options: RequestOptions): Flow<PagingData<Transaction>>
    fun insertTransaction(transaction: Transaction): Result<Unit>
}