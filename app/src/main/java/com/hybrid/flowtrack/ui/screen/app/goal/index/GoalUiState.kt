package com.hybrid.flowtrack.ui.screen.app.goal.index

import com.hybrid.flowtrack.R
import com.hybrid.flowtrack.domain.app.goal.entities.Category
import com.hybrid.flowtrack.domain.app.goal.entities.Goal
import com.hybrid.flowtrack.domain.app.goal.entities.GoalSummary

data class GoalUiState(
    val goalList: List<GoalSummaryUi> = emptyList<GoalSummaryUi>(),
    val isLoading: Boolean = true
)

data class GoalSummaryUi(
    val goal: GoalUi,
    val balance: Double
)

data class GoalUi(
    val id: Long,
    val title: String,
    val target: Double,
    val category: Category,
)

fun Goal.toUi(): GoalUi {
    return GoalUi(
        id = id,
        title = title,
        target = target,
        category = category
    )
}

fun GoalSummary.toUi(): GoalSummaryUi {
    return GoalSummaryUi(
        goal = goal.toUi(),
        balance = balance
    )
}

enum class GoalAction(val value: Int) {
    DETAILS(R.string.details),
    EDIT(R.string.edit),
    DELETE(R.string.delete)
}

data class GoalActionPrompts(
    val showBottomSheet: Boolean = false,
    val goalId: Long = 0
)