package com.hybrid.flowtrack.ui.screen.app.goal.index

sealed class GoalEvent {
    data class ShowError(val errorMessage: String) : GoalEvent()
}
