package com.hybrid.flowtrack.domain.app.goal.usecase

import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.goal.entities.Goal
import com.hybrid.flowtrack.domain.app.goal.repository.GoalRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class InsertGoalUseCase @Inject constructor(
    private val goalRepository: GoalRepository
) {
    suspend operator fun invoke(goal: Goal): Result<Unit>{
        return withContext(Dispatchers.IO) { goalRepository.insertGoal(goal) }
    }
}