package com.hybrid.flowtrack.domain.app.goal.repository

import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.goal.entities.Goal
import com.hybrid.flowtrack.domain.app.goal.entities.GoalSummary
import kotlinx.coroutines.flow.Flow

interface GoalRepository {
    fun getGoalPaging(): Flow<Result<List<GoalSummary>>>
    fun getGoal(id:Long): Flow<Goal>
    suspend fun insertGoal(goal: Goal): Result<Unit>
    suspend fun deleteGoal(goalId: Long): Result<Unit>
}