package com.zachvlat.gamelibrary.library.util

internal fun secondsToMinutes(seconds: Int?): Int? =
    seconds?.takeIf { it > 0 }?.let { (it + 59) / 60 }

internal fun formatMinutes(minutes: Int?): String? {
    if (minutes == null || minutes <= 0) return null
    val hours = minutes / 60
    val remaining = minutes % 60
    return when {
        hours > 0 && remaining > 0 -> "${hours}h ${remaining}m"
        hours > 0 -> "${hours}h"
        else -> "${remaining}m"
    }
}
