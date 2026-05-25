package com.hybrid.flowtrack.core.room.entities

import androidx.room.Embedded
import com.hybrid.flowtrack.core.room.entities.goal.GoalEntity
import com.hybrid.flowtrack.core.room.entities.goal.toGoal
import com.hybrid.flowtrack.domain.app.goal.entities.GoalSummary

data class GoalSummaryEntity(
    @Embedded
    val goal: GoalEntity,
    val balance: Double
)

fun GoalSummaryEntity.toDomain(): GoalSummary{
    return GoalSummary(
        goal = goal.toGoal(),
        balance = balance
    )
}