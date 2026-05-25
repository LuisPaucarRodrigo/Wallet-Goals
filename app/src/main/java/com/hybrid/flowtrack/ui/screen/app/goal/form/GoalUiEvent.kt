package com.hybrid.flowtrack.ui.screen.app.goal.form

import com.hybrid.flowtrack.domain.app.goal.entities.Category
import java.time.LocalDate

sealed class GoalFormEvent(){
    data class TitleChanged(val title:String):GoalFormEvent()
    data class TargetChanged(val target:String):GoalFormEvent()
    data class CategoryChanged(val category: Category) : GoalFormEvent()
    data class DeadLineChanged(val deadLine: LocalDate):GoalFormEvent()
}