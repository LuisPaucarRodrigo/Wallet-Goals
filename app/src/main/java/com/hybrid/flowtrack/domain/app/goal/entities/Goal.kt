package com.hybrid.flowtrack.domain.app.goal.entities

import com.hybrid.flowtrack.R
import java.time.LocalDate

data class Goal(
    val id:Long,
    val title:String,
    val target:Double,
    val category:Category,
    val deadLine: LocalDate
)

enum class Category(
    val value: String,
    val valueUi: Int
) {
    TRAVEL("Travel", R.string.travel),
    VACATION("Vacation", R.string.vacation),
    PASSPORT("Passport", R.string.passport),
    CAR("Car", R.string.car),
    MOTORCYCLE("Motorcycle", R.string.motorcycle),
    EDUCATION("Education", R.string.education),
    MARRIED("Married", R.string.married),
    LAPTOP("Laptop", R.string.laptop),
    HOUSE("House", R.string.house),
    GIFT("Gift", R.string.gift),
    OTHERS("Others", R.string.others)
}