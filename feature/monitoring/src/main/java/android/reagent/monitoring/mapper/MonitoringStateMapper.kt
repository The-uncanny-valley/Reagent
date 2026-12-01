package android.reagent.monitoring.mapper

import android.reagent.domain.model.MonitoringState
import android.reagent.monitoring.R

internal fun MonitoringState.displayName(): Int =
    when (this) {
        MonitoringState.UNRESTRICTED -> R.string.monitoring_network_status_unrestricted
        MonitoringState.WHITE_LIST_ACTIVE -> R.string.monitoring_network_status_white_list_active
        MonitoringState.WHITELIST_SUSPECTED -> R.string.monitoring_network_status_white_list_suspected
        MonitoringState.UNAVAILABLE -> R.string.monitoring_network_status_unavailable
        else -> R.string.monitoring_network_status_unknown
    }