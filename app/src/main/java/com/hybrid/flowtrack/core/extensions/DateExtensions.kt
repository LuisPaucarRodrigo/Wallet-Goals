package com.hybrid.flowtrack.core.extensions

import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.YearMonth
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.util.Locale

fun Long.toLocalDate(): LocalDate {
    val instant = Instant.ofEpochMilli(this)
    val date = instant.atZone(ZoneOffset.UTC).toLocalDate()
    return date
}

fun Long.toLocalDateTime(): LocalDateTime {
    val instant = Instant.ofEpochMilli(this)
    val date = instant.atZone(ZoneOffset.UTC).toLocalDateTime()
    return date
}

fun String.toLocalDate(): LocalDate {
    return LocalDate.parse(this)
}

fun LocalDate.toLong(): Long {
    return this
        .atStartOfDay(ZoneOffset.UTC)
        .toInstant()
        .toEpochMilli()
}

fun LocalDateTime.toLong(): Long {
    return this
        .atZone(ZoneOffset.UTC)
        .toInstant()
        .toEpochMilli()
}

fun YearMonth.toStringDate(): String {
    val format = DateTimeFormatter.ofPattern("MMMM yyyy", Locale.getDefault())
    return this.format(format)
}

fun LocalDate.toFormat():String{
    val format = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    return this.format(format)
}

fun LocalTime.toFormat():String{
    val format = DateTimeFormatter.ofPattern("HH:mm")
    return this.format(format)
}

fun LocalDateTime.toFormat():String{
    val format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
    return this.format(format)
}