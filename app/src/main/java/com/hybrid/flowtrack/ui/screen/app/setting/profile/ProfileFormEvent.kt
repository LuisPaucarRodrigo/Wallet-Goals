package com.hybrid.flowtrack.ui.screen.app.setting.profile

import com.hybrid.flowtrack.domain.app.setting.entities.Gender
import com.hybrid.flowtrack.domain.app.setting.entities.Nationality
import java.time.LocalDate

sealed class ProfileFormEvent {
    data class FullNameChanged(val fullName:String): ProfileFormEvent()
    data class NationalityChanged(val nationality: Nationality): ProfileFormEvent()
    data class GenderChanged(val gender: Gender): ProfileFormEvent()
    data class BirthDayChanged(val birthDay: LocalDate): ProfileFormEvent()
    data class PhoneNumberChanged(val phoneNumber:String): ProfileFormEvent()
}