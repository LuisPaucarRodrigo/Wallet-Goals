package com.hybrid.flowtrack.core.room.entities.profile

import com.hybrid.flowtrack.domain.app.setting.entities.Profile

fun ProfileEntity.toProfile(): Profile{
    return Profile(
        id = id,
        fullName = fullName,
        nationality = nationality,
        gender = gender,
        birthDay = birthDay,
        phoneNumber = phoneNumber
    )
}

fun Profile.toProfileEntity(): ProfileEntity{
    return ProfileEntity(
        id = id,
        fullName = fullName,
        nationality = nationality,
        gender = gender,
        birthDay = birthDay,
        phoneNumber = phoneNumber
    )
}