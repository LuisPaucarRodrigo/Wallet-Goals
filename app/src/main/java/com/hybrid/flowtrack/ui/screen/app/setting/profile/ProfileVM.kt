package com.hybrid.flowtrack.ui.screen.app.setting.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.setting.usecase.GetProfileUseCase
import com.hybrid.flowtrack.domain.app.setting.usecase.UpdateProfileUseCase
import com.hybrid.flowtrack.domain.app.setting.validate.ValidatePhoneNumberUseCase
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
class ProfileVM @Inject constructor(
    private val updateProfileUseCase: UpdateProfileUseCase,
    private val getProfileUseCase: GetProfileUseCase,
    private val validateBasicTextUseCase: ValidateBasicTextUseCase,
    private val validateBasicDateUseCase: ValidateBasicDateUseCase,
    private val validatePhoneNumberUseCase: ValidatePhoneNumberUseCase
) : ViewModel() {

    private val _formUiState: MutableStateFlow<ProfileFormUiState> = MutableStateFlow(
        ProfileFormUiState())
    val formUiState: StateFlow<ProfileFormUiState> get() = _formUiState

    private val _eventUiState: MutableSharedFlow<ProfileUiEvent> = MutableSharedFlow()
    val eventUiState: SharedFlow<ProfileUiEvent> get() = _eventUiState

    init { getProfile() }

    fun getProfile(){
        viewModelScope.launch {
            getProfileUseCase().collect{ result ->
                result?.let {
                    val data = it.toProfileForm()
                    val formError = ProfileFormError().isTrue()
                    _formUiState.update {
                        it.copy( profile = data, profileError = formError)
                    }
                }
            }
        }
    }

    fun onAction(action: ProfileFormEvent){
        when(action){
            is ProfileFormEvent.BirthDayChanged -> {
                val data = action.birthDay
                val error = validateBasicDateUseCase(data)
                _formUiState.update {
                    it.copy(
                        profile = it.profile.copy(birthDay = data),
                        profileError = it.profileError.copy(birthDayError = error)
                    )
                }
            }
            is ProfileFormEvent.FullNameChanged -> {
                val data = action.fullName
                val error = validateBasicTextUseCase(data)
                _formUiState.update {
                    it.copy(
                        profile = it.profile.copy(fullName = data),
                        profileError = it.profileError.copy(fullNameError = error)
                    )
                }
            }
            is ProfileFormEvent.GenderChanged -> {
                val data = action.gender
                val error = true
                _formUiState.update {
                    it.copy(
                        profile = it.profile.copy(gender = data),
                        profileError = it.profileError.copy(genderError = error)
                    )
                }
            }
            is ProfileFormEvent.NationalityChanged -> {
                val data = action.nationality
                val error = true
                _formUiState.update {
                    it.copy(
                        profile = it.profile.copy(nationality = data),
                        profileError = it.profileError.copy(nationalityError = error)
                    )
                }
            }
            is ProfileFormEvent.PhoneNumberChanged -> {
                val data = action.phoneNumber
                val error = validatePhoneNumberUseCase(data)
                _formUiState.update {
                    it.copy(
                        profile = it.profile.copy(phoneNumber = data),
                        profileError = it.profileError.copy(phoneNumberError = error)
                    )
                }
            }
        }
    }

    fun canSave(): Boolean {
        val formError = formUiState.value.profileError
        return formError.fullNameError == true && formError.nationalityError == true &&
                formError.genderError == true && formError.birthDayError == true &&
                formError.phoneNumberError == true
    }

    fun onSave(){
        viewModelScope.launch {
            _formUiState.update { it.copy( isLoading = true ) }
            val data = formUiState.value.profile
            val result = updateProfileUseCase(data.toProfile())
            when(result){
                is Result.Error -> {
                    _eventUiState.emit(ProfileUiEvent.ShowError(result.errorMessage))
                }
                is Result.Success -> {
                    _formUiState.update { it.copy( isLoading = false ) }
                    _eventUiState.emit(ProfileUiEvent.BackToSetting)
                }
            }
        }
    }
}