package com.hybrid.flowtrack.core.room.entities.profile

import androidx.room.TypeConverter
import com.hybrid.flowtrack.core.extensions.toFormat
import com.hybrid.flowtrack.core.extensions.toLocalDate
import java.time.LocalDate

class BirthDayConverter {
    @TypeConverter
    fun fromBirthDay(date: LocalDate): String = date.toFormat()

    @TypeConverter
    fun toBirthDay(value: String): LocalDate {
        return value.toLocalDate()
    }
}