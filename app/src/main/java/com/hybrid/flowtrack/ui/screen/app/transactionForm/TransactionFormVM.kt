package com.hybrid.flowtrack.ui.screen.app.transactionForm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.transaction.entities.TransactionType
import com.hybrid.flowtrack.domain.app.transaction.usecase.InsertTransactionUseCase
import com.hybrid.flowtrack.domain.app.share.validate.ValidateBasicAmountUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TransactionFormVM @Inject constructor(
    private val insertTransactionUseCase: InsertTransactionUseCase,
    private val validateBasicAmountUseCase: ValidateBasicAmountUseCase
) : ViewModel() {
    private val _formUiState: MutableStateFlow<TransactionFormUiState> =
        MutableStateFlow(TransactionFormUiState())
    val formUiState: StateFlow<TransactionFormUiState> get() = _formUiState

    private val _eventUiState: MutableSharedFlow<TransactionResultEvent> = MutableSharedFlow()
    val eventUiState: SharedFlow<TransactionResultEvent> get() = _eventUiState

    private var _goalId: Long? = null

    fun onUpdate(goalId: Long?) {
        _goalId = goalId
        val cat = _goalId != null
        _formUiState.update {
            it.copy(
                transactionForm = it.transactionForm.copy(goalId = _goalId),
                transactionFormError = it.transactionFormError.copy(categoryError = cat)
            )
        }
    }

    fun onAction(action: TransactionUiEvent) {
        when (action) {
            is TransactionUiEvent.AmountChanged -> {
                val data = action.amount
                val error = validateBasicAmountUseCase(data)
                _formUiState.update {
                    it.copy(
                        transactionForm = it.transactionForm.copy(amount = data),
                        transactionFormError = it.transactionFormError.copy(amountError = error)
                    )
                }
            }

            is TransactionUiEvent.DateChanged -> {
                val data = action.date
                _formUiState.update {
                    it.copy(
                        transactionForm = it.transactionForm.copy(date = data)
                    )
                }
            }

            is TransactionUiEvent.CategoryChanged -> {
                val data = action.category
                val error = true
                _formUiState.update {
                    it.copy(
                        transactionForm = it.transactionForm.copy(category = data),
                        transactionFormError = it.transactionFormError.copy(categoryError = error)
                    )
                }
            }

            is TransactionUiEvent.TypeChanged -> {
                val data = action.type
                needCategory(_goalId, data)
                val error = true
                _formUiState.update {
                    it.copy(
                        transactionForm = it.transactionForm.copy(type = data),
                        transactionFormError = it.transactionFormError.copy(
                            typeError = error
                        )
                    )
                }
            }

            is TransactionUiEvent.TimeChanged -> {
                val data = action.time
                _formUiState.update {
                    it.copy(
                        transactionForm = it.transactionForm.copy(time = data)
                    )
                }
            }
        }
    }

    fun needCategory(goalId: Long?, type: TransactionType) {
        val form = formUiState.value.transactionForm
        val need = goalId == null && type == TransactionType.WITHDRAW
        val categoryValid = if (need) {
            form.category != null
        } else {
            true
        }
        _formUiState.update {
            it.copy(
                transactionFormError = it.transactionFormError.copy(
                    categoryError = categoryValid
                )
            )
        }
        if (type == TransactionType.DEPOSIT) {
            _formUiState.update {
                it.copy(
                    transactionForm = it.transactionForm.copy(category = null)
                )
            }
        }
    }

    fun canSave(): Boolean {
        val error = formUiState.value.transactionFormError
        return error.amountError == true && error.dateError == true &&
                error.categoryError == true && error.typeError == true &&
                error.timeError == true
    }

    fun onSave() {
        viewModelScope.launch {
            val data = formUiState.value
            val result = insertTransactionUseCase(data.transactionForm.toDomain())
            when (result) {
                is Result.Error -> _eventUiState.emit(TransactionResultEvent.Error(errorMessage = result.errorMessage))
                is Result.Success<*> -> _eventUiState.emit(TransactionResultEvent.BackToWallet)
            }
        }
    }
}