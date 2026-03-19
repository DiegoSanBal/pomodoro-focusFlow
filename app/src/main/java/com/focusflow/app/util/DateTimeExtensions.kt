package com.focusflow.app.util

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

fun LocalDateTime.formatTime(): String {
    return this.format(DateTimeFormatter.ofPattern("HH:mm"))
}

fun LocalDateTime.formatDateTime(): String {
    return this.format(DateTimeFormatter.ofPattern("MMM dd, HH:mm"))
}

fun LocalDate.formatDate(): String {
    return this.format(DateTimeFormatter.ofPattern("MMM dd, yyyy"))
}

fun LocalDate.dayName(): String {
    return this.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.getDefault())
}

fun Long.toLocalDateTime(): LocalDateTime {
    return LocalDateTime.ofEpochSecond(
        this / 1000,
        (this % 1000 * 1_000_000).toInt(),
        java.time.ZoneId.systemDefault().rules.getOffset(java.time.Instant.ofEpochMilli(this))
    )
}

fun LocalDateTime.toEpochMillis(): Long {
    return this.atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli()
}
