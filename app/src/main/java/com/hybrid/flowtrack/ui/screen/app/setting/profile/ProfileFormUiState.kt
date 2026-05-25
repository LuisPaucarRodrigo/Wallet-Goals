package com.hybrid.flowtrack.ui.screen.app.setting.profile

import com.hybrid.flowtrack.domain.app.setting.entities.Gender
import com.hybrid.flowtrack.domain.app.setting.entities.Nationality
import java.time.LocalDate

data class ProfileFormUiState(
    val profile: ProfileForm = ProfileForm(),
    val profileError: ProfileFormError = ProfileFormError(),
    val isLoading: Boolean = false
)

data class ProfileForm(
    val id: Long = 0,
    val fullName: String = "",
    val nationality: Nationality? = null,
    val gender: Gender? = null,
    val birthDay: LocalDate? = null,
    val phoneNumber: String = ""
)

data class ProfileFormError(
    val fullNameError: Boolean? = null,
    val nationalityError: Boolean? = null,
    val genderError: Boolean? = null,
    val birthDayError: Boolean? = null,
    val phoneNumberError: Boolean? = null,
)