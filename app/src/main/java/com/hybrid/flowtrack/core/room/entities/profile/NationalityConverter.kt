package com.hybrid.flowtrack.core.room.entities.profile

import androidx.room.TypeConverter
import com.hybrid.flowtrack.domain.app.setting.entities.Nationality

class NationalityConverter {
    @TypeConverter
    fun fromNationality(value: Nationality): String = value.value

    @TypeConverter
    fun toNationality(value: String): Nationality {
        return Nationality.entries.firstOrNull {
            it.value == value
        } ?: Nationality.PERUVIAN
    }
}