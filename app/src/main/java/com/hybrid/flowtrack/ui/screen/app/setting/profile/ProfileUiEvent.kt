package com.hybrid.flowtrack.ui.screen.app.setting.profile

sealed class ProfileUiEvent(){
    data class ShowError(val errorMessage:String): ProfileUiEvent()
    data object BackToSetting: ProfileUiEvent()
}