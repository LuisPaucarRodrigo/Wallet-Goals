package com.hybrid.flowtrack.ui.screen.app.wallet

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.transaction.entities.RequestOptions
import com.hybrid.flowtrack.domain.app.transaction.usecase.GetSummaryTransactionUseCase
import com.hybrid.flowtrack.domain.app.transaction.usecase.GetTransactionUseCase
import com.hybrid.flowtrack.ui.components.lists.toUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WalletVM @Inject constructor(
    private val getSummaryTransactionUseCase: GetSummaryTransactionUseCase,
    private val getTransactionUseCase: GetTransactionUseCase,
) : ViewModel() {

    private val _uiState: MutableStateFlow<WalletUiState> = MutableStateFlow(WalletUiState())
    val uiState: StateFlow<WalletUiState> get() = _uiState

    private val _eventUiState: MutableSharedFlow<WalletResultEvent> = MutableSharedFlow()
    val eventUiState: SharedFlow<WalletResultEvent> get() = _eventUiState

    init {
        getData()
    }

    private fun getData() {
        viewModelScope.launch {
            launch {
                getSummaryTransactionUseCase(RequestOptions.General).collect { result ->
                    when (result) {
                        is Result.Error -> {
                            _eventUiState.emit(WalletResultEvent.Error(result.errorMessage))
                        }

                        is Result.Success -> {
                            _uiState.update {
                                it.copy(
                                    transactionTotal = it.transactionTotal.copy(
                                        transactionSummary = result.data,
                                        isLoading = false
                                    )
                                )
                            }
                        }
                    }
                }
            }

            launch {
                getTransactionUseCase(RequestOptions.General).collect { result ->
                    val transactionList = result.map { to -> to.toUiState() }
                    _uiState.update {
                        it.copy(
                            transactionList = it.transactionList.copy(
                                isLoading = false,
                                transactionList = transactionList
                            )
                        )
                    }
                }
            }
        }
    }
}