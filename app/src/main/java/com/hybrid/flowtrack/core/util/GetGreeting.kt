package com.hybrid.flowtrack.core.util

import com.hybrid.flowtrack.R
import java.time.LocalTime

fun getGreeting(): Int {
    val hour = LocalTime.now().hour

    return when (hour) {
        in 0..11 -> R.string.good_morning
        in 12..17 -> R.string.good_afternoon
        else -> R.string.good_evening
    }
}