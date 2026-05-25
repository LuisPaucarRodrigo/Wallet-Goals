package com.hybrid.flowtrack.data.transaction

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.hybrid.flowtrack.core.room.dao.TransactionDao
import com.hybrid.flowtrack.core.room.entities.transaction.toTransaction
import com.hybrid.flowtrack.core.room.entities.transaction.toTransactionEntity
import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.transaction.entities.RequestOptions
import com.hybrid.flowtrack.domain.app.transaction.repository.TransactionRepository
import com.hybrid.flowtrack.domain.app.transaction.entities.Transaction
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TransactionRepositoryImpl @Inject constructor(
    private val transactionDao: TransactionDao
) : TransactionRepository {

    override fun getTotalByGoal(options: RequestOptions): Flow<Result<Double>> {
        return when (options) {
            is RequestOptions.ById -> {
                transactionDao.getTotalByType(options.id)
                    .map { Result.Success(it) }
                    .catch { e ->
                        Result.Error(e.message ?: "Unknown error")
                    }
            }

            RequestOptions.General -> {
                transactionDao.getTotalByType()
                    .map { Result.Success(it) }
                    .catch { e ->
                        Result.Error(e.message ?: "Unknown error")
                    }
            }
        }
    }

    override fun getTransaction(options: RequestOptions): Flow<List<Transaction>> {
        return when (options) {
            is RequestOptions.ById -> {
                println("esperandod2${options.id}")
                val result = transactionDao.getTransaction(options.id)
                result.map { it.map { to -> to.toTransaction() } }
            }

            RequestOptions.General -> {
                val result = transactionDao.getTransaction()
                result.map { it.map { to -> to.toTransaction() } }
            }
        }
    }

    override fun getTransactionPaging(
        options: RequestOptions
    ): Flow<PagingData<Transaction>> {
        val pagingSourceFactory = when (options) {
            is RequestOptions.ById -> {
                transactionDao.getTransactionPaging(options.id)
            }

            RequestOptions.General -> {
                transactionDao.getTransactionPaging()
            }
        }
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { pagingSourceFactory }
        ).flow.map { pagingData ->
            pagingData.map { it.toTransaction() }
        }
    }

    override fun insertTransaction(
        transaction: Transaction
    ): Result<Unit> {
        val data = transaction.toTransactionEntity()
        return try {
            transactionDao.insertTransaction(data)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }
}