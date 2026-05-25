package com.hybrid.flowtrack.core.room.entities.profile

import androidx.room.TypeConverter
import com.hybrid.flowtrack.domain.app.setting.entities.Gender

class ProfileConverter {
    @TypeConverter
    fun fromGender(gender: Gender): String = gender.value

    @TypeConverter
    fun toGender(value: String): Gender {
        return Gender.entries.firstOrNull {
            it.value == value
        } ?: Gender.MALE
    }
}