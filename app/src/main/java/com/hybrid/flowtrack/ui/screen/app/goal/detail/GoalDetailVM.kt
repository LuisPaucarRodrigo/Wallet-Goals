package com.hybrid.flowtrack.ui.screen.app.goal.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.goal.usecase.GetGoalUseCase
import com.hybrid.flowtrack.domain.app.transaction.entities.RequestOptions
import com.hybrid.flowtrack.domain.app.transaction.usecase.GetSummaryTransactionUseCase
import com.hybrid.flowtrack.domain.app.transaction.usecase.GetTransactionUseCase
import com.hybrid.flowtrack.ui.components.lists.toUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GoalDetailVM @Inject constructor(
    private val getTransactionUseCase: GetTransactionUseCase,
    private val getSummaryTransactionUseCase: GetSummaryTransactionUseCase,
    private val getGoalUseCase: GetGoalUseCase
) : ViewModel() {
    private val _uiState: MutableStateFlow<GoalDetailsUiState> =
        MutableStateFlow(GoalDetailsUiState())
    val uiState: StateFlow<GoalDetailsUiState> get() = _uiState

    private var _goalId: Long? = null

    fun setGoalId(goalId: Long?) {
        _goalId = goalId
        getData()
    }

    private fun getData() {
        viewModelScope.launch {
            launch {
                _goalId?.let {
                    getTransactionUseCase(RequestOptions.ById(it)).collect { result ->
                        val transactionList = result.map { to -> to.toUiState() }
                        _uiState.update {
                            it.copy(
                                transactionList = it.transactionList.copy(
                                    transactionList = transactionList,
                                    isLoading = false
                                )
                            )
                        }
                    }
                }
            }

            launch {
                _goalId?.let {
                    getSummaryTransactionUseCase(RequestOptions.ById(it)).collect { result ->
                        when (result) {
                            is Result.Error -> TODO()
                            is Result.Success -> {
                                _uiState.update {
                                    it.copy(
                                        transactionTotal = it.transactionTotal.copy(
                                            transactionSummary = result.data.toFloat(),
                                            isLoading = false
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
            launch {
                _goalId?.let {
                    getGoalUseCase(it).collect { result ->
                        _uiState.update {
                            it.copy(
                                goal = it.goal.copy(
                                    goalUiState = result.toUiState(),
                                    isLoading = false
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}