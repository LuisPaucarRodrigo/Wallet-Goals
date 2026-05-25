package com.hybrid.flowtrack.domain.app.setting.entities

import com.hybrid.flowtrack.R
import java.time.LocalDate

enum class Gender(
    val value: String,
    val valueUi: Int
) {
    FEMALE("Female", R.string.female),
    MALE("Male", R.string.male)
}

data class Profile(
    val id: Long,
    val fullName: String,
    val nationality: Nationality,
    val gender: Gender,
    val birthDay: LocalDate,
    val phoneNumber: String
)

enum class Nationality(
    val value: String,
    val valueUi: Int
) {
    ARGENTINIAN("Argentinian", R.string.argentinian),
    BOLIVIAN("Bolivian", R.string.bolivian),
    BRAZILIAN("Brazilian", R.string.brazilian),
    CHILEAN("Chilean", R.string.chilean),
    COLOMBIAN("Colombian", R.string.colombian),
    ECUADORIAN("Ecuadorian", R.string.ecuadorian),
    PARAGUAYAN("Paragu`ayan", R.string.paraguayan),
    PERUVIAN("Peruvian", R.string.peruvian),
    URUGUAYAN("Uruguayan", R.string.uruguayan),
    VENEZUELAN("Venezuelan", R.string.venezuelan),
    COSTA_RICAN("Costa Rican", R.string.costa_rican),
    CUBAN("Cuban", R.string.cuban),
    SALVADORAN("Salvadoran", R.string.salvadoran),
    GUATEMALAN("Guatemalan", R.string.guatemalan),
    HONDURAN("Honduran", R.string.honduran),
    NICARAGUAN("Nicaraguan", R.string.nicaraguan),
    PANAMANIAN("Panamanian", R.string.panamanian),
    MEXICAN("Mexican", R.string.mexican),
    PUERTO_RICAN("Puerto Rican", R.string.puerto_rican)
}



