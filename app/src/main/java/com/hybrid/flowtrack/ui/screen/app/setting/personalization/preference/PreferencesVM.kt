package com.hybrid.flowtrack.ui.screen.app.setting.personalization.preference

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.setting.entities.toUserSetting
import com.hybrid.flowtrack.domain.app.setting.usecase.GetSettingsUseCase
import com.hybrid.flowtrack.domain.app.setting.usecase.UpdateSettingsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PreferencesVM @Inject constructor(
    private val getSettingsUseCase: GetSettingsUseCase,
    private val updateSettingsUseCase: UpdateSettingsUseCase
) : ViewModel() {

    private val _formUiState: MutableStateFlow<PreferenceFormUiState> =
        MutableStateFlow(PreferenceFormUiState())
    val formUiState: StateFlow<PreferenceFormUiState> get() = _formUiState

    init {
        getPreference()
    }

    fun getPreference() {
        viewModelScope.launch {
            getSettingsUseCase().collect { result ->
                _formUiState.update { it.copy(preference = result.toPreferenceForm()) }
            }
        }
    }

    fun onAction(action: PreferenceFormAction) {
        when (action) {
            is PreferenceFormAction.ThemesChanged -> {
                _formUiState.update {
                    it.copy(
                        preference = it.preference.copy(themes = action.theme)
                    )
                }
                onSave()
            }
        }
    }

    private fun onSave() {
        viewModelScope.launch {
            val data = formUiState.value.preference.toUserSetting()
            val result = updateSettingsUseCase(data)
            when (result) {
                is Result.Error -> {}
                is Result.Success<*> -> {}
            }
        }
    }
}