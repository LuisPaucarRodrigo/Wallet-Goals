package com.hybrid.flowtrack.ui.screen.app.setting

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.session.entities.Session
import com.hybrid.flowtrack.domain.session.usecase.UpdateSessionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingVM @Inject constructor(
    private val updateSessionUseCase: UpdateSessionUseCase
) : ViewModel() {
    fun onLogout() {
        viewModelScope.launch {
            val result = updateSessionUseCase(
                Session(isLoggedIn = false, hasAccount = true)
            )
            when(result){
                is Result.Error -> {  }
                is Result.Success -> {  }
            }
        }
    }
}