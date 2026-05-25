package com.hybrid.flowtrack.data.goal

import com.hybrid.flowtrack.core.room.dao.GoalDao
import com.hybrid.flowtrack.core.room.entities.toDomain
import com.hybrid.flowtrack.core.room.entities.goal.toGoal
import com.hybrid.flowtrack.core.room.entities.goal.toGoalEntity
import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.goal.entities.Goal
import com.hybrid.flowtrack.domain.app.goal.entities.GoalSummary
import com.hybrid.flowtrack.domain.app.goal.repository.GoalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GoalRepositoryImpl @Inject constructor(
    private val goalDao: GoalDao
) : GoalRepository {

    override fun getGoalPaging(): Flow<Result<List<GoalSummary>>> {
        val result = goalDao.getGoalSummaryPaging()
        return result.map { Result.Success(it.map { to -> to.toDomain() }) }
            .catch { e -> Result.Error(e.message ?: "Unknown error") }
    }

    override fun getGoal(id: Long): Flow<Goal> {
        val result = goalDao.getGoal(id)
        return result.map { it.toGoal() }
    }

    override suspend fun insertGoal(goal: Goal): Result<Unit> {
        return try {
            val data = goal.toGoalEntity()
            goalDao.insertGoal(data)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }

    override suspend fun deleteGoal(goalId: Long): Result<Unit> {
        return try {
            goalDao.deleteGoal(goalId)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }
}