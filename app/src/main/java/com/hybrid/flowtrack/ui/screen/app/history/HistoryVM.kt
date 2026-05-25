package com.hybrid.flowtrack.ui.screen.app.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.insertSeparators
import androidx.paging.map
import com.hybrid.flowtrack.core.extensions.toStringDate
import com.hybrid.flowtrack.domain.app.transaction.entities.RequestOptions
import com.hybrid.flowtrack.domain.app.transaction.usecase.GetTransactionPagingUseCase
import com.hybrid.flowtrack.ui.components.lists.toUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HistoryVM @Inject constructor(
    private val getTransactionPagingUseCase: GetTransactionPagingUseCase
) : ViewModel() {

    private var _transactions: MutableStateFlow<PagingData<HistoryUiState>> =
        MutableStateFlow(PagingData.empty())
    val transactions: StateFlow<PagingData<HistoryUiState>> get() = _transactions

    private val _formUiState: MutableStateFlow<FormSearchUiState> =
        MutableStateFlow(FormSearchUiState())
    val formUiState: StateFlow<FormSearchUiState> get() = _formUiState

    private var _goalId: Long? = null

    fun setGoalId(goalId: Long?) {
        _goalId = goalId
        observerSearch()
    }

    fun observerSearch() {
        viewModelScope.launch {
            val requestOptions = _goalId?.let { RequestOptions.ById(it) } ?: RequestOptions.General
            getTransactionPagingUseCase(requestOptions)
                .map { list ->
                    list
                        .map { HistoryUiState.Transaction(it.toUiState()) }
                        .insertSeparators { before, after ->
                            if (after == null) return@insertSeparators null

                            val beforeYearMonth = before?.transactionUiState?.date?.let {
                                    java.time.YearMonth.from(it)
                                }

                            val afterYearMonth = java.time.YearMonth.from(
                                    after.transactionUiState.date
                                )

                            if (beforeYearMonth != afterYearMonth) {

                                HistoryUiState.Month(
                                    month = afterYearMonth.toStringDate()
                                )

                            } else {
                                null
                            }
                        }
                }
                .collect { result ->
                    _transactions.value = result
                }

        }
    }
}