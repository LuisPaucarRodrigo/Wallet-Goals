package com.hybrid.flowtrack.ui.screen.app.goal.form

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.goal.usecase.GetGoalUseCase
import com.hybrid.flowtrack.domain.app.goal.usecase.InsertGoalUseCase
import com.hybrid.flowtrack.domain.app.share.validate.ValidateBasicAmountUseCase
import com.hybrid.flowtrack.domain.app.share.validate.ValidateBasicDateUseCase
import com.hybrid.flowtrack.domain.app.share.validate.ValidateBasicTextUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GoalFormVM @Inject constructor(
    private val insertGoalUseCase: InsertGoalUseCase,
    private val getGoalUseCase: GetGoalUseCase,
    private val validateBasicTextUseCase: ValidateBasicTextUseCase,
    private val validateBasicDateUseCase: ValidateBasicDateUseCase,
    private val validateBasicAmountUseCase: ValidateBasicAmountUseCase
) : ViewModel() {

    private val _formUiState: MutableStateFlow<GoalFormUiState> =
        MutableStateFlow(GoalFormUiState())
    val formUiState: StateFlow<GoalFormUiState> get() = _formUiState

    private val _eventUiState: MutableSharedFlow<GoalResultEvent> = MutableSharedFlow()
    val eventUiState: SharedFlow<GoalResultEvent> get() = _eventUiState

    fun setGoalId(goalId: Long) {
        viewModelScope.launch {
            getGoalUseCase(goalId).collect { result ->
                _formUiState.update {
                    it.copy(
                        goal = result.toUiForm(), goalError = GoalFormError().isTrue()
                    )
                }
            }
        }
    }

    fun canSave(): Boolean {
        val error = formUiState.value.goalError
        return error.titleError == true && error.targetError == true &&
                error.categoryError == true && error.deadLineError == true
    }

    fun onAction(action: GoalFormEvent) {
        when (action) {
            is GoalFormEvent.DeadLineChanged -> {
                val data = action.deadLine
                val error = validateBasicDateUseCase(data)
                _formUiState.update {
                    it.copy(
                        goal = it.goal.copy(deadLine = data),
                        goalError = it.goalError.copy(deadLineError = error)
                    )
                }
            }

            is GoalFormEvent.TargetChanged -> {
                val data = action.target
                val error = validateBasicAmountUseCase(data)
                _formUiState.update {
                    it.copy(
                        goal = it.goal.copy(target = data),
                        goalError = it.goalError.copy(targetError = error)
                    )
                }
            }

            is GoalFormEvent.TitleChanged -> {
                val data = action.title
                val error = validateBasicTextUseCase(data)
                _formUiState.update {
                    it.copy(
                        goal = it.goal.copy(title = data),
                        goalError = it.goalError.copy(titleError = error)
                    )
                }
            }

            is GoalFormEvent.CategoryChanged -> {
                val data = action.category
                val error = true
                _formUiState.update {
                    it.copy(
                        goal = it.goal.copy(category = data),
                        goalError = it.goalError.copy(categoryError = error)
                    )
                }
            }
        }
    }

    fun onSave() {
        viewModelScope.launch {
            val form = formUiState.value.goal.toGoal()
            val result = insertGoalUseCase(form)
            when (result) {
                is Result.Error -> {
                    _eventUiState.emit(GoalResultEvent.Error(result.errorMessage))
                }

                is Result.Success -> {
                    _eventUiState.emit(GoalResultEvent.BackToWallet)
                }
            }
        }
    }
}