package com.hybrid.flowtrack.core.room.entities.goal

import com.hybrid.flowtrack.core.extensions.toLocalDate
import com.hybrid.flowtrack.core.extensions.toLong
import com.hybrid.flowtrack.domain.app.goal.entities.Goal

fun Goal.toGoalEntity(): GoalEntity {
    return GoalEntity(
        id = id,
        title = title,
        target = target,
        category = category,
        deadLine = deadLine.toLong()
    )
}

fun GoalEntity.toGoal(): Goal {
    return Goal(
        id = id,
        title = title,
        target = target,
        category = category,
        deadLine = deadLine.toLocalDate()
    )
}