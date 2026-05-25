package com.hybrid.flowtrack.ui.screen.app.setting.profile

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Female
import androidx.compose.material.icons.outlined.Male
import com.hybrid.flowtrack.R
import com.hybrid.flowtrack.domain.app.setting.entities.Gender
import com.hybrid.flowtrack.domain.app.setting.entities.Nationality
import com.hybrid.flowtrack.domain.app.setting.entities.Profile
import com.hybrid.flowtrack.ui.components.DropdownOptions

fun ProfileForm.toProfile():Profile{
    return Profile(
        id = id,
        fullName = fullName,
        nationality = requireNotNull(nationality),
        gender = requireNotNull(gender),
        birthDay = requireNotNull(birthDay),
        phoneNumber = phoneNumber
    )
}

fun Profile.toProfileForm(): ProfileForm{
    return ProfileForm(
        id = id,
        fullName = fullName,
        nationality = nationality,
        gender = gender,
        birthDay = birthDay,
        phoneNumber = phoneNumber
    )
}

fun ProfileFormError.isTrue():ProfileFormError{
    return ProfileFormError(
        fullNameError = true,
        nationalityError = true,
        genderError = true,
        birthDayError = true,
        phoneNumberError = true
    )
}

fun Gender.toDropdownOptions():DropdownOptions<Gender>{
    return when(this){
        Gender.FEMALE -> DropdownOptions(value = this,label = this.valueUi, icon = Icons.Outlined.Female)
        Gender.MALE -> DropdownOptions(value = this, label = this.valueUi, icon = Icons.Outlined.Male)
    }
}

fun Nationality.toDropdownOptions(): DropdownOptions<Nationality>{
    return when(this){
        Nationality.ARGENTINIAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.argentina)
        Nationality.BOLIVIAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.bolivia)
        Nationality.BRAZILIAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.brazil)
        Nationality.CHILEAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.chile)
        Nationality.COLOMBIAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.colombia)
        Nationality.ECUADORIAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.ecuador)
        Nationality.PARAGUAYAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.paraguay)
        Nationality.PERUVIAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.peru)
        Nationality.URUGUAYAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.uruguay)
        Nationality.VENEZUELAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.venezuela)
        Nationality.COSTA_RICAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.costa_rica)
        Nationality.CUBAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.cuba)
        Nationality.SALVADORAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.el_salvador)
        Nationality.GUATEMALAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.guatemala)
        Nationality.HONDURAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.honduras)
        Nationality.NICARAGUAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.nicaragua)
        Nationality.PANAMANIAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.panama)
        Nationality.MEXICAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.mexico)
        Nationality.PUERTO_RICAN -> DropdownOptions(value = this,label = this.valueUi, iconDrawable = R.drawable.puerto_rico)
    }
}