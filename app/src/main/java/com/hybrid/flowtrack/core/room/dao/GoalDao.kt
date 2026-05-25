package com.hybrid.flowtrack.core.room.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.hybrid.flowtrack.core.room.entities.goal.GoalEntity
import com.hybrid.flowtrack.core.room.entities.GoalSummaryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GoalDao {

    @Query("SELECT g.*, COALESCE(SUM(CASE WHEN t.type = 'Deposit' THEN t.amount WHEN t.type = 'Withdraw' THEN -t.amount ELSE 0 END ), 0) AS balance FROM GoalTable g LEFT JOIN TransactionTable t ON t.goal_id = g.id GROUP BY g.id")
    fun getGoalSummaryPaging(): Flow<List<GoalSummaryEntity>>

    @Query("SELECT * FROM GoalTable WHERE id=:goalId")
    fun getGoal(goalId: Long): Flow<GoalEntity>

    @Upsert
    suspend fun insertGoal(goalEntity: GoalEntity): Unit

    @Query("DELETE FROM GoalTable WHERE id = :goalId")
    suspend fun deleteGoal(goalId:Long): Unit

}