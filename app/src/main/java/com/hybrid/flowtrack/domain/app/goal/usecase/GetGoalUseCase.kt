package com.hybrid.flowtrack.domain.app.goal.usecase

import com.hybrid.flowtrack.domain.app.goal.entities.Goal
import com.hybrid.flowtrack.domain.app.goal.repository.GoalRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class GetGoalUseCase @Inject constructor(
    private val goalRepository: GoalRepository
) {
    operator fun invoke(goalId: Long): Flow<Goal> {
        return goalRepository.getGoal(goalId).flowOn(Dispatchers.IO)
    }
}