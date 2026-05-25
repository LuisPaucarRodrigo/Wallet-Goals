package com.hybrid.flowtrack.ui.navigation.root

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hybrid.flowtrack.domain.session.usecase.GetSessionStatesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RootVM @Inject constructor(
    private val getSessionStatesUseCase: GetSessionStatesUseCase
) : ViewModel() {

    private val _uiState: MutableStateFlow<RootState> = MutableStateFlow(RootState.Loading)
    val uiState: StateFlow<RootState> get() = _uiState

    init {
        getSession()
    }

    fun getSession() {
        viewModelScope.launch {
            getSessionStatesUseCase().collect { result ->
                _uiState.value =
                    if (result.isLoggedIn) RootState.Authenticated else RootState.Unauthenticated
            }
        }
    }
}