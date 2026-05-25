package com.hybrid.flowtrack.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hybrid.flowtrack.domain.app.setting.usecase.GetSettingsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainVm @Inject constructor(
    private val getThemeUseCase: GetSettingsUseCase
) : ViewModel() {

    private val _uiState:MutableStateFlow<UiState> = MutableStateFlow(UiState())
    val uiState:StateFlow<UiState> get() = _uiState

    init { getTheme() }

    private fun getTheme(){
        viewModelScope.launch {
            getThemeUseCase().collect{ result ->
                _uiState.update {
                    it.copy(theme = result.theme)
                }
            }
        }
    }
}