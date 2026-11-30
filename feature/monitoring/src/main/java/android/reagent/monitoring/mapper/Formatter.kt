package android.reagent.monitoring.mapper

import java.text.DateFormat
import java.util.Date

internal fun formatTimestamp(timestamp: Long?): String =
    timestamp?.let {
        DateFormat.getDateTimeInstance(
            DateFormat.SHORT,
            DateFormat.SHORT
        ).format(Date(it))
    } ?: "Never"