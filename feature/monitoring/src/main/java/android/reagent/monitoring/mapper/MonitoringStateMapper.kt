package android.reagent.monitoring.mapper

import android.reagent.domain.model.MonitoringState

internal fun MonitoringState.displayName(): String =
    when (this) {
        MonitoringState.UNRESTRICTED -> "Unrestricted"
        MonitoringState.WHITE_LIST_ACTIVE -> "Whitelist active"
        MonitoringState.WHITELIST_SUSPECTED -> "Whitelist suspected"
        MonitoringState.UNAVAILABLE -> "Network unavailable"
        else -> "Unknown"
    }