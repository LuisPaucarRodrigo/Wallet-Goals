package com.hybrid.flowtrack.core.room.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.hybrid.flowtrack.core.room.entities.transaction.TransactionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {

    @Query("SELECT * FROM TransactionTable WHERE goal_id = :goalId ORDER BY date DESC LIMIT 10 ")
    fun getTransaction(goalId: Long): Flow<List<TransactionEntity>>

    @Query("SELECT * FROM TransactionTable WHERE goal_id IS NULL ORDER BY date DESC LIMIT 10 ")
    fun getTransaction(): Flow<List<TransactionEntity>>

    @Query("SELECT * FROM TransactionTable WHERE goal_id = :goalId ORDER BY date DESC")
    fun getTransactionPaging(goalId: Long): PagingSource<Int, TransactionEntity>

    @Query("SELECT * FROM TransactionTable WHERE goal_id IS NULL ORDER BY date DESC")
    fun getTransactionPaging(): PagingSource<Int, TransactionEntity>

    @Query("SELECT COALESCE(SUM(CASE WHEN type = 'Deposit' THEN amount WHEN type = 'Withdraw' THEN -amount ELSE 0 END ), 0) FROM TransactionTable WHERE goal_id = :goalId")
    fun getTotalByType(goalId: Long): Flow<Double>

    @Query("SELECT COALESCE(SUM(CASE WHEN type = 'Deposit' THEN amount WHEN type = 'Withdraw' THEN -amount ELSE 0 END ), 0) FROM TransactionTable WHERE goal_id IS NULL")
    fun getTotalByType(): Flow<Double>

    @Query("SELECT COALESCE(SUM(amount),0) FROM transactiontable WHERE goal_id = :goalId")
    fun getTotalTransactionByGoalId(goalId: Long): Flow<Double>

    @Insert
    fun insertTransaction(transactionEntity: TransactionEntity): Unit

}