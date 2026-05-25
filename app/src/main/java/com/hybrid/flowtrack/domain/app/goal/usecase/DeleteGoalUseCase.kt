package com.hybrid.flowtrack.domain.app.goal.usecase

import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.goal.repository.GoalRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class DeleteGoalUseCase @Inject constructor(
    private val goalRepository: GoalRepository
) {
    suspend operator fun invoke(goalId: Long): Result<Unit> {
        return withContext(Dispatchers.IO) { goalRepository.deleteGoal(goalId) }
    }
}