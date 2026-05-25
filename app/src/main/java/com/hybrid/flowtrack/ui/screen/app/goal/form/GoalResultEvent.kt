package com.hybrid.flowtrack.ui.screen.app.goal.form

sealed class GoalResultEvent{
    data class Error(val errorMessage:String): GoalResultEvent()
    data object BackToWallet: GoalResultEvent()
}