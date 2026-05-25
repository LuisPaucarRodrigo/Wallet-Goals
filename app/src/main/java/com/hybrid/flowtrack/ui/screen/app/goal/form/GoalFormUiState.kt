package com.hybrid.flowtrack.ui.screen.app.goal.form

import androidx.compose.runtime.Composable
import com.hybrid.flowtrack.R
import com.hybrid.flowtrack.domain.app.goal.entities.Category
import com.hybrid.flowtrack.domain.app.goal.entities.Goal
import com.hybrid.flowtrack.ui.components.DropdownOptions
import java.time.LocalDate


data class GoalFormUiState(
    val goal: GoalForm = GoalForm(),
    val goalError: GoalFormError = GoalFormError(),
    val isLoading: Boolean = false
)

data class GoalForm(
    val id: Long = 0,
    val title: String = "",
    val target: String = "",
    val category: Category? = null,
    val deadLine: LocalDate? = null
)

data class GoalFormError(
    val titleError: Boolean? = null,
    val targetError: Boolean? = null,
    val categoryError: Boolean? = null,
    val deadLineError: Boolean? = null
)

fun GoalForm.toGoal(): Goal {
    return Goal(
        id = id,
        title = title,
        target = target.toDouble(),
        category = requireNotNull(category),
        deadLine = requireNotNull(deadLine)
    )
}

fun Goal.toUiForm(): GoalForm {
    return GoalForm(
        id = id,
        title = title,
        target = target.toString(),
        category = category,
        deadLine = deadLine
    )
}

fun GoalFormError.isTrue(): GoalFormError {
    return GoalFormError(
        categoryError = true,
        titleError = true,
        targetError = true,
        deadLineError = true
    )
}

@Composable
fun Category.toDropdownOptions(): DropdownOptions<Category> {
    return when (this) {
        Category.TRAVEL -> {
            DropdownOptions(
                value = this,
                label = this.valueUi,
                iconDrawable = R.drawable.travel
            )
        }

        Category.VACATION -> {
            DropdownOptions(
                value = this,
                label = this.valueUi,
                iconDrawable = R.drawable.vacation
            )
        }

        Category.PASSPORT -> {
            DropdownOptions(
                value = this,
                label = this.valueUi,
                iconDrawable = R.drawable.passport
            )
        }

        Category.CAR -> {
            DropdownOptions(
                value = this,
                label = this.valueUi,
                iconDrawable = R.drawable.newcar
            )
        }

        Category.MOTORCYCLE -> {
            DropdownOptions(
                value = this,
                label = this.valueUi,
                iconDrawable = R.drawable.motorcycle
            )
        }

        Category.EDUCATION -> {
            DropdownOptions(
                value = this,
                label = this.valueUi,
                iconDrawable = R.drawable.university
            )
        }

        Category.MARRIED -> {
            DropdownOptions(
                value = this,
                label = this.valueUi,
                iconDrawable = R.drawable.married
            )
        }

        Category.LAPTOP -> {
            DropdownOptions(
                value = this,
                label = this.valueUi,
                iconDrawable = R.drawable.laptop
            )
        }

        Category.HOUSE -> {
            DropdownOptions(
                value = this,
                label = this.valueUi,
                iconDrawable = R.drawable.house
            )
        }

        Category.GIFT -> {
            DropdownOptions(
                value = this,
                label = this.valueUi,
                iconDrawable = R.drawable.gift
            )
        }

        Category.OTHERS -> {
            DropdownOptions(
                value = this,
                label = this.valueUi,
            )
        }
    }
}
