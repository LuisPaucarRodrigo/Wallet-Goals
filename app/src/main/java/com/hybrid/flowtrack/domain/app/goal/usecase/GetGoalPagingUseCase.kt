package com.hybrid.flowtrack.domain.app.goal.usecase

import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.goal.entities.GoalSummary
import com.hybrid.flowtrack.domain.app.goal.repository.GoalRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class GetGoalPagingUseCase @Inject constructor(
    private val goalRepository: GoalRepository
) {
    operator fun invoke(): Flow<Result<List<GoalSummary>>> {
        return goalRepository.getGoalPaging().flowOn(Dispatchers.IO)
    }
}