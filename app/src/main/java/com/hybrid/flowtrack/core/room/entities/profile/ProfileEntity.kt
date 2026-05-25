package com.hybrid.flowtrack.core.room.entities.profile

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.hybrid.flowtrack.domain.app.setting.entities.Gender
import com.hybrid.flowtrack.domain.app.setting.entities.Nationality
import java.time.LocalDate

@Entity(tableName = "ProfileTable")
data class ProfileEntity(
    @PrimaryKey(autoGenerate = true)
    val id:Long,
    val fullName:String,
    val nationality: Nationality,
    val gender: Gender,
    val birthDay: LocalDate,
    val phoneNumber:String
)