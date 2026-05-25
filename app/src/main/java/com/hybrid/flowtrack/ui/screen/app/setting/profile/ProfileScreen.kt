package com.hybrid.flowtrack.ui.screen.app.setting.profile

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.hybrid.flowtrack.R
import com.hybrid.flowtrack.core.extensions.toFormat
import com.hybrid.flowtrack.domain.app.setting.entities.Gender
import com.hybrid.flowtrack.domain.app.setting.entities.Nationality
import com.hybrid.flowtrack.ui.components.AppTextField
import com.hybrid.flowtrack.ui.components.DatePickerModal
import com.hybrid.flowtrack.ui.components.Dropdown
import com.hybrid.flowtrack.ui.components.Error
import com.hybrid.flowtrack.ui.components.Gallery
import com.hybrid.flowtrack.ui.screen.app.setting.composable.SettingsTemplate
import com.hybrid.flowtrack.ui.theme.LocalExtraColors
import kotlinx.coroutines.delay

@Composable
fun ProfileScreen(
    backToSetting: () -> Unit,
    profileVM: ProfileVM = hiltViewModel<ProfileVM>(),
) {
    var openDateDialog by rememberSaveable { mutableStateOf(false) }
    var wantToOpen by rememberSaveable { mutableStateOf(false) }
    val genderList = Gender.entries.map { it.toDropdownOptions() }
    val nationalityList = Nationality.entries.map { it.toDropdownOptions() }
    val form by profileVM.formUiState.collectAsState()
    var error by remember { mutableStateOf(Error()) }

    LaunchedEffect(Unit) {
        profileVM.eventUiState.collect { event ->
            when (event) {
                ProfileUiEvent.BackToSetting -> {
                    backToSetting()
                }

                is ProfileUiEvent.ShowError -> {
                    error = Error(showError = true, errorMessage = event.errorMessage)
                    delay(2000)
                    error = Error()
                }
            }
        }
    }

    SettingsTemplate(
        title = stringResource(R.string.profile),
        error = error,
        description = stringResource(R.string.description_profile)
    ) {
        Column {
            AppTextField(
                title = stringResource(R.string.full_name),
                value = form.profile.fullName,
                enabled = !form.isLoading,
                bgField = LocalExtraColors.current.settingFormBg,
                titleColor = LocalExtraColors.current.settingFormLabel,
                isError = form.profileError.fullNameError == false,
                onValueChange = { profileVM.onAction(ProfileFormEvent.FullNameChanged(it)) },
                placeholder = stringResource(R.string.enter_full_name),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Person,
                        contentDescription = stringResource(R.string.full_name),
                        tint = LocalExtraColors.current.settingFormIcon
                    )
                }
            )

            Dropdown(
                title = stringResource(R.string.country_nationality),
                placeholder = stringResource(R.string.select_country_nationality),
                selected = form.profile.nationality,
                onValueChange = { profileVM.onAction(ProfileFormEvent.NationalityChanged(it)) },
                options = nationalityList,
                enabled = !form.isLoading,
            )

            Dropdown(
                title = stringResource(R.string.gender),
                placeholder = stringResource(R.string.select_gender),
                selected = form.profile.gender,
                onValueChange = { profileVM.onAction(ProfileFormEvent.GenderChanged(it)) },
                options = genderList,
                enabled = !form.isLoading,
            )

            AppTextField(
                title = stringResource(R.string.date_of_birth),
                value = form.profile.birthDay?.toFormat(),
                enabled = !form.isLoading,
                bgField = LocalExtraColors.current.settingFormBg,
                titleColor = LocalExtraColors.current.settingFormLabel,
                readOnly = true,
                isError = form.profileError.birthDayError == false,
                onValueChange = { },
                secondOnClick = { openDateDialog = true },
                placeholder = stringResource(R.string.enter_date_of_birth),
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.DateRange,
                        contentDescription = stringResource(R.string.date_of_birth),
                        tint = LocalExtraColors.current.settingFormIcon
                    )
                }
            )

            AppTextField(
                title = stringResource(R.string.enter_phone_number),
                value = form.profile.phoneNumber,
                enabled = !form.isLoading,
                bgField = LocalExtraColors.current.settingFormBg,
                titleColor = LocalExtraColors.current.settingFormLabel,
                isError = form.profileError.phoneNumberError == false,
                onValueChange = { profileVM.onAction(ProfileFormEvent.PhoneNumberChanged(it)) },
                placeholder = stringResource(R.string.enter_phone_number),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Phone
                ),
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Phone,
                        contentDescription = stringResource(R.string.phone_number),
                        tint = LocalExtraColors.current.settingFormIcon
                    )
                }
            )
            Spacer(modifier = Modifier.weight(1f))
            OutlinedButton(
                shape = RoundedCornerShape(13.dp),
                modifier = Modifier
                    .fillMaxWidth(),
                colors = ButtonColors(
                    containerColor = LocalExtraColors.current.settingFormEnabled,
                    contentColor = LocalExtraColors.current.settingFormEnabled,
                    disabledContainerColor = LocalExtraColors.current.settingFormDisabled,
                    disabledContentColor = LocalExtraColors.current.settingFormDisabled
                ),
                enabled = profileVM.canSave() && !form.isLoading,
                onClick = { profileVM.onSave() }
            ) {
                Text(
                    text = stringResource(R.string.save),
                    color = LocalExtraColors.current.settingFormButton,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(5.dp)
                )
            }
        }
    }

    Gallery(
        wantToShow = wantToOpen,
        onImageCanceled = { wantToOpen = false },
        onImageSelected = {
            wantToOpen = false
        }
    )

    DatePickerModal(
        openDateDialog = openDateDialog,
        onDateChanged = { profileVM.onAction(ProfileFormEvent.BirthDayChanged(it)) },
        onDismiss = { openDateDialog = false },
    )
}

