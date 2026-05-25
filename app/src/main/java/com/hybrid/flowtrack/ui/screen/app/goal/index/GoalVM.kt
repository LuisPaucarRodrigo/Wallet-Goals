package com.hybrid.flowtrack.ui.screen.app.goal.index

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.goal.usecase.DeleteGoalUseCase
import com.hybrid.flowtrack.domain.app.goal.usecase.GetGoalPagingUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GoalVM @Inject constructor(
    private val getGoalPagingUseCase: GetGoalPagingUseCase,
    private val deleteGoalUseCase: DeleteGoalUseCase
) : ViewModel() {

    private val _uiState: MutableStateFlow<GoalUiState> = MutableStateFlow(GoalUiState())
    val uiState: StateFlow<GoalUiState> get() = _uiState

    private val _event: MutableSharedFlow<GoalEvent> = MutableSharedFlow()
    val event: SharedFlow<GoalEvent> get() = _event

    init {
        getGoal()
    }

    fun onDelete(goal: Long) {
        viewModelScope.launch {
            val result = deleteGoalUseCase(goal)
            when (result) {
                is Result.Error -> {
                    println("dadsadsad${result.errorMessage}")
                    _event.emit(GoalEvent.ShowError(result.errorMessage))
                }

                is Result.Success -> { Unit }
            }
        }
    }

    private fun getGoal() {
        viewModelScope.launch {
            getGoalPagingUseCase()
                .collect { result ->
                    when (result) {
                        is Result.Error -> {
                            _event.emit(GoalEvent.ShowError(result.errorMessage))
                        }

                        is Result.Success -> {
                            _uiState.update {
                                it.copy(
                                    goalList = result.data.map { m -> m.toUi() }, isLoading = false
                                )
                            }
                        }
                    }

                }
        }
    }
}